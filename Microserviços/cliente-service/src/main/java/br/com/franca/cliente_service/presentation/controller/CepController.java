package br.com.franca.cliente_service.presentation.controller;

import br.com.franca.cliente_service.domain.usecases.BuscarEnderecoPorCepUseCase;
import br.com.franca.cliente_service.util.EnderecoUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ceps")
@Tag(name = "CEP", description = "Integracao API de CEP")
public class CepController {

    private final BuscarEnderecoPorCepUseCase buscarEnderecoPorCepUseCase;

    public CepController(BuscarEnderecoPorCepUseCase buscarEnderecoPorCepUseCase) {
        this.buscarEnderecoPorCepUseCase = buscarEnderecoPorCepUseCase;
    }

    @Operation(summary = "Busca CEP", description = "Retorna o endereço com base no CEP digitado")
    @GetMapping("/buscarCep/{cep}")
    public ResponseEntity<EnderecoUtil> buscarCep(@PathVariable String cep) {
        EnderecoUtil endereco = buscarEnderecoPorCepUseCase.buscar(cep);
        return ResponseEntity.ok(endereco);
    }
}