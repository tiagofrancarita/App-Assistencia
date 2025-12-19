package br.com.franca.cliente_service.application.usecase;

import br.com.franca.cliente_service.application.dto.ClienteDTO;
import br.com.franca.cliente_service.application.dto.ClienteUsuarioResponse;
import br.com.franca.cliente_service.application.dto.UsuarioCreateRequest;
import br.com.franca.cliente_service.application.dto.UsuarioCreateResponse;
import br.com.franca.cliente_service.application.mapper.ClienteMapper;
import br.com.franca.cliente_service.domain.model.Cliente;
import br.com.franca.cliente_service.domain.model.Endereco;
import br.com.franca.cliente_service.domain.repository.ClienteRepository;
import br.com.franca.cliente_service.domain.usecases.BuscarEnderecoPorCepUseCase;
import br.com.franca.cliente_service.domain.usecases.ClienteUseCase;
import br.com.franca.cliente_service.exceptions.*;
import br.com.franca.cliente_service.infrastructure.config.AuthProperties;
import br.com.franca.cliente_service.infrastructure.feing.AuthClient;
import br.com.franca.cliente_service.infrastructure.persistence.ClienteJpaRepository;
import br.com.franca.cliente_service.util.DataValidator;
import br.com.franca.cliente_service.util.EmailUtil;
import br.com.franca.cliente_service.util.EnderecoUtil;
import br.com.franca.cliente_service.util.ValidadorCPF;
import feign.FeignException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ClienteUseCaseImpl implements ClienteUseCase {

    private static final Logger log = LoggerFactory.getLogger(ClienteUseCaseImpl.class);


    private final ClienteMapper clienteMapper;
    private final BuscarEnderecoPorCepUseCase buscarEnderecoPorCepUseCase;
    private final ClienteRepository clienteRepository;
    private final ClienteJpaRepository clienteJpaRepository;
    private final AuthClient  authClient;
    private final AuthProperties authProperties;



    public ClienteUseCaseImpl(ClienteMapper clienteMapper, ClienteRepository clienteRepository, BuscarEnderecoPorCepUseCase buscarEnderecoPorCepUseCase, ClienteJpaRepository clienteJpaRepository, AuthClient authClient, AuthProperties authProperties) {
        this.clienteMapper = clienteMapper;
        this.clienteRepository = clienteRepository;
        this.buscarEnderecoPorCepUseCase = buscarEnderecoPorCepUseCase;
        this.clienteJpaRepository = clienteJpaRepository;
        this.authClient = authClient;
        this.authProperties = authProperties;
    }

    @Override
    public List<Cliente> buscarPorIds(List<Long> ids) {
        log.info("Buscando clientes pelos IDs: {}", ids);
        List<Cliente> clientes = clienteJpaRepository.findAllById(ids);
        if (clientes.isEmpty()) {
            log.warn("Nenhum cliente encontrado para os IDs: {}", ids);
        } else {
            log.info("Clientes encontrados: {}", clientes.size());
        }
        return clientes;
    }


    @Override
    public ClienteUsuarioResponse cadastrar(ClienteDTO clienteDTO) {

        log.info("[CLIENTE] Iniciando cadastro | nome={} | email={}",
                clienteDTO.getNome(), clienteDTO.getEmail());

        // 1️⃣ Validações de negócio
        validarClienteDTO(clienteDTO);

        // 2️⃣ Integração com API de CEP
        if (clienteDTO.getEndereco() != null
                && clienteDTO.getEndereco().getCep() != null) {

            log.info("[CLIENTE] Integração ViaCEP | cep={}",
                    clienteDTO.getEndereco().getCep());

            preencherEnderecoAutomaticamente(clienteDTO);

        } else {
            log.warn("[CLIENTE] CEP não informado, integração ignorada");
        }

        // 3️⃣ Persistência do cliente
        Cliente cliente = clienteMapper.toEntity(clienteDTO);
        Cliente clienteSalvo = clienteRepository.salvar(cliente);

        log.info("[CLIENTE] Cliente salvo | clienteId={}",
                clienteSalvo.getId());

        try {
            // 4️⃣ Montagem do request para o ms-auth
            UsuarioCreateRequest usuarioRequest =
                    UsuarioCreateRequest.builder()
                            .nome(clienteSalvo.getNome())
                            .email(clienteSalvo.getEmail())
                            .cpf(clienteSalvo.getCpfCnpj())
                            .origem("CLIENTE")
                            .externalId(clienteSalvo.getId())
                            .build();

            log.info("[CLIENTE → AUTH] Criando usuário | clienteId={}",
                    clienteSalvo.getId());

            log.debug("[CLIENTE → AUTH] Payload enviado: {}",
                    usuarioRequest);

            // 5️⃣ Chamada ao ms-auth
            UsuarioCreateResponse usuarioCriado = authClient.criarUsuario(usuarioRequest, authProperties.getInternalApiKey()
                    );

            if (usuarioCriado == null || usuarioCriado.getId() == null) {
                throw new IllegalStateException(
                        "Usuário criado retornou nulo ou sem ID"
                );
            }

            log.info("[AUTH → CLIENTE] Usuário criado | usuarioId={} | username={}",
                    usuarioCriado.getId(), usuarioCriado.getUsername());

            // 6️⃣ Vinculação cliente ↔ usuário
            clienteSalvo.setUsuarioId(usuarioCriado.getId());
            clienteRepository.salvar(clienteSalvo);

            log.info("[CLIENTE] Cliente vinculado ao usuário | clienteId={} | usuarioId={}",
                    clienteSalvo.getId(), usuarioCriado.getId());

            // 7️⃣ Montagem da resposta final
            ClienteUsuarioResponse clienteUsuarioResponse = new ClienteUsuarioResponse();

            // 🔹 Dados do cliente
            clienteUsuarioResponse.setClienteId(clienteSalvo.getId());
            clienteUsuarioResponse.setNomeCliente(clienteSalvo.getNome());
            clienteUsuarioResponse.setEmailCliente(clienteSalvo.getEmail());
            clienteUsuarioResponse.setCpfCnpj(clienteSalvo.getCpfCnpj());
            clienteUsuarioResponse.setTelefone(clienteSalvo.getTelefone());
            clienteUsuarioResponse.setDataDeNascimento(clienteSalvo.getDataDeNascimento());

            clienteUsuarioResponse.setRua(clienteSalvo.getEndereco().getRua());
            clienteUsuarioResponse.setNumero(clienteSalvo.getEndereco().getNumero());
            clienteUsuarioResponse.setComplemento(clienteSalvo.getEndereco().getComplemento());
            clienteUsuarioResponse.setBairro(clienteSalvo.getEndereco().getBairro());
            clienteUsuarioResponse.setCidade(clienteSalvo.getEndereco().getCidade());
            clienteUsuarioResponse.setEstado(clienteSalvo.getEndereco().getEstado());
            clienteUsuarioResponse.setCep(clienteSalvo.getEndereco().getCep());

            // 🔹 Dados do usuário
            clienteUsuarioResponse.setUsuarioId(usuarioCriado.getId());
            clienteUsuarioResponse.setUsername(usuarioCriado.getUsername());
            clienteUsuarioResponse.setSenha(usuarioCriado.getSenha()); // ⚠️ somente no cadastro
            clienteUsuarioResponse.setPrimeiroAcesso(true);

            return clienteUsuarioResponse;

        } catch (FeignException ex) {

            log.error("[CLIENTE → AUTH] Erro ao criar usuário | status={} | body={}",
                    ex.status(), ex.contentUTF8(), ex);

            log.warn("[CLIENTE] Rollback cliente | clienteId={}",
                    clienteSalvo.getId());

            clienteRepository.deletar(clienteSalvo);

            throw new RuntimeException(
                    "Erro ao criar usuário de autenticação", ex
            );

        } catch (Exception ex) {

            log.error("[CLIENTE] Erro inesperado no cadastro", ex);

            log.warn("[CLIENTE] Rollback cliente | clienteId={}",
                    clienteSalvo.getId());

            clienteRepository.deletar(clienteSalvo);
            throw ex;
        }
    }

    private void validarClienteDTO(ClienteDTO clienteDTO) {
        log.info("Validando CPF: {}", clienteDTO.getCpfCnpj());
        if (!ValidadorCPF.isCPF(clienteDTO.getCpfCnpj())) {
            log.error("CPF inválido: {}", clienteDTO.getCpfCnpj());
            throw new CPFInvalidoException("CPF inválido: " + clienteDTO.getCpfCnpj());
        }

        log.info("Validando e-mail: {}", clienteDTO.getEmail());
        if (!EmailUtil.isEmailValido(clienteDTO.getEmail())) {
            log.error("E-mail inválido: {}", clienteDTO.getEmail());
            throw new EmailInvalidoException("E-mail inválido: " + clienteDTO.getEmail());
        }

        log.info("Verificando se e-mail já existe no banco: {}", clienteDTO.getEmail());
        if (clienteRepository.existsByEmail(clienteDTO.getEmail())) {
            log.error("E-mail já cadastrado: {}", clienteDTO.getEmail());
            throw new EmailJaExistenteException("E-mail já cadastrado: " + clienteDTO.getEmail());
        }

        log.info("Validando data de nascimento: {}", clienteDTO.getDataDeNascimento());
        if (!DataValidator.isDataValida(clienteDTO.getDataDeNascimento())) {
            log.error("Data de nascimento inválida ou futura: {}", clienteDTO.getDataDeNascimento());
            throw new DataNascimentoInvalidaException("Data de nascimento inválida ou futura: " + clienteDTO.getDataDeNascimento());
        }

        if (!DataValidator.isMaiorDeIdade(clienteDTO.getDataDeNascimento())) {
            log.error("Cliente menor de 18 anos: {}", clienteDTO.getDataDeNascimento());
            throw new ClienteMenorDeIdadeException("O cliente deve ter no mínimo 18 anos.");
        }
    }

    private void preencherEnderecoAutomaticamente(ClienteDTO clienteDTO) {

        String cep = clienteDTO.getEndereco().getCep();

        log.info("[CLIENTE → CEP] Buscando endereço automático | cep={}", cep);

        try {
            EnderecoUtil enderecoUtil = buscarEnderecoPorCepUseCase.buscar(cep);

            if (enderecoUtil == null
                    || enderecoUtil.getLogradouro() == null
                    || enderecoUtil.getBairro() == null
                    || enderecoUtil.getCidade() == null
                    || enderecoUtil.getEstado() == null) {

                log.error("[CLIENTE → CEP] Endereço incompleto retornado | cep={}", cep);
                throw new RuntimeException("Endereço incompleto para o CEP: " + cep);
            }

            clienteDTO.getEndereco().setRua(enderecoUtil.getLogradouro());
            clienteDTO.getEndereco().setBairro(enderecoUtil.getBairro());
            clienteDTO.getEndereco().setCidade(enderecoUtil.getCidade());
            clienteDTO.getEndereco().setEstado(enderecoUtil.getEstado());

            log.info("[CLIENTE → CEP] Endereço preenchido com sucesso | {}",
                    enderecoUtil);

        } catch (Exception e) {

            log.error("[CLIENTE → CEP] Erro ao buscar endereço | cep={} | erro={}",
                    cep, e.getMessage(), e);

            throw new RuntimeException(
                    "Erro ao buscar endereço automático para CEP: " + cep, e
            );
        }
    }

    @Override
    public Cliente buscarPorId(Long id) {
        log.info("Iniciando busca por cliente. ID={}", id);

        if (id == null || id <= 0) {
            log.error("ID inválido fornecido: {}", id);
            throw new IdInvalidoException("ID inválido: " + id);
        }

        Cliente cliente = clienteRepository.buscarPorId(id)
                .orElseThrow(() -> {
                    log.error("Cliente não encontrado com ID={}", id);
                    return new ClienteNotFoundException(id);
                });

        log.info("Cliente encontrado com sucesso. ID={}, Nome={}", cliente.getId(), cliente.getNome());
        return cliente;
    }

    @Override
    public List<Cliente> listarTodos() {
        log.info("Iniciando listagem de todos os clientes.");

        List<Cliente> clientes = clienteRepository.listarTodos();

        if (clientes == null || clientes.isEmpty()) {
            log.warn("Nenhum cliente encontrado.");
            throw new NenhumClienteEncontradoException();
        }

        log.info("Listagem concluída. Total de clientes encontrados: {}", clientes.size());
        return clientes;
    }

    @Override
    public Cliente atualizar(ClienteDTO clienteDTO, Long id) {
        log.info("Iniciando atualização do cliente: {}", id);

        log.info("Buscando registro do cliente na base de dados ID: {}", id);
        Cliente existente = clienteRepository.buscarPorId(id)
                .orElseThrow(() -> {
                    log.error("Cliente não encontrado: {}", id);
                    return new ClienteNotFoundException(id);
                });

        log.info("Verificando CPF / CNPJ duplicado na base dados");
        if (clienteDTO.getCpfCnpj() != null &&
                clienteRepository.existsByCpfCnpjAndIdNot(clienteDTO.getCpfCnpj(), id)) {
            log.error("CPF/CNPJ duplicado detectado: {}", clienteDTO.getCpfCnpj());
            throw new CpfCnpjDuplicadoException(clienteDTO.getCpfCnpj());
        }


        log.info("Verificando e-mail duplicado na base dados");
        if (clienteDTO.getEmail() != null &&
                clienteRepository.existsByEmailAndIdNot(clienteDTO.getEmail(), id)) {
            log.error("E-mail duplicado detectado: {}", clienteDTO.getEmail());
            throw new EmailJaExistenteException(clienteDTO.getEmail());
        }


        log.info("Validando e-mail");
        if (clienteDTO.getEmail() != null && !EmailUtil.isEmailValido(clienteDTO.getEmail())) {
            log.error("E-mail inválido: {}", clienteDTO.getEmail());
            throw new EmailInvalidoException("E-mail inválido: " + clienteDTO.getEmail());
        }

        // Atualizando os campos, somente se não forem nulos
        log.info("Iniciando a atualização de dados.");
        if (clienteDTO.getNome() != null && !clienteDTO.getNome().isBlank()) {
            existente.setNome(clienteDTO.getNome());
        }

        if (clienteDTO.getCpfCnpj() != null && !clienteDTO.getCpfCnpj().isBlank()) {
            existente.setCpfCnpj(clienteDTO.getCpfCnpj());
        }

        if (clienteDTO.getTelefone() != null) {
            existente.setTelefone(clienteDTO.getTelefone());
        }

        if (clienteDTO.getEmail() != null && !clienteDTO.getEmail().isBlank()) {
            existente.setEmail(clienteDTO.getEmail());
        }

        if (clienteDTO.getDataDeNascimento() != null) {
            existente.setDataDeNascimento(clienteDTO.getDataDeNascimento());
        }

        // Atualizando endereço, se necessário
        if (clienteDTO.getEndereco() != null) {
            Endereco endereco = existente.getEndereco();
            if (clienteDTO.getEndereco().getCep() != null) {
                endereco.setCep(clienteDTO.getEndereco().getCep());
            }
            if (clienteDTO.getEndereco().getNumero() != null) {
                endereco.setNumero(clienteDTO.getEndereco().getNumero());
            }
            if (clienteDTO.getEndereco().getComplemento() != null) {
                endereco.setComplemento(clienteDTO.getEndereco().getComplemento());
            }
            if (clienteDTO.getEndereco().getRua() != null) {
                endereco.setRua(clienteDTO.getEndereco().getRua());
            }
            if (clienteDTO.getEndereco().getBairro() != null) {
                endereco.setBairro(clienteDTO.getEndereco().getBairro());
            }
            if (clienteDTO.getEndereco().getCidade() != null) {
                endereco.setCidade(clienteDTO.getEndereco().getCidade());
            }
            if (clienteDTO.getEndereco().getEstado() != null) {
                endereco.setEstado(clienteDTO.getEndereco().getEstado());
            }
            existente.setEndereco(endereco);
        }

        log.info("Iniciando a persistencia de dados atualizado na base dados. ");

        Cliente salvarClienteAtualizado = clienteRepository.salvar(existente);
        log.info("Cliente atualizado com sucesso: {}", salvarClienteAtualizado.getId());

        return salvarClienteAtualizado;
    }

    @Override
    public ResponseEntity<Map<String, Object>> deletar(Cliente cliente) {
        log.info("Iniciando exclusão do cliente ID {}", cliente.getId());

        Cliente existente = clienteRepository.buscarPorId(cliente.getId())
                .orElseThrow(() -> new ClienteNotFoundException(cliente.getId()));

        clienteRepository.deletar(existente);
        log.info("Cliente ID {} deletado com sucesso", cliente.getId());

        Map<String, Object> response = new HashMap<>();
        response.put("status", "sucesso");
        response.put("mensagem", "Cliente deletado com sucesso");
        response.put("clienteId", cliente.getId());

        return ResponseEntity.ok(response);
    }
}