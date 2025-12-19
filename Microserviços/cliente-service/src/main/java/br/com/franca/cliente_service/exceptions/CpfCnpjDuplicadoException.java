package br.com.franca.cliente_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class CpfCnpjDuplicadoException extends RuntimeException {
    public CpfCnpjDuplicadoException(String cpfCnpj) {
        super("Já existe um cliente com CPF/CNPJ " + cpfCnpj);
    }}
