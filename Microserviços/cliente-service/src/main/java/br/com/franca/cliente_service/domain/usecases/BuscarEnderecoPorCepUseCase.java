package br.com.franca.cliente_service.domain.usecases;

import br.com.franca.cliente_service.util.EnderecoUtil;

public interface BuscarEnderecoPorCepUseCase {
    EnderecoUtil buscar(String cep);

}
