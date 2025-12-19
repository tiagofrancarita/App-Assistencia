package br.com.franca.cliente_service.util;

import java.time.LocalDate;
import java.time.Period;

public class DataValidator {

    private DataValidator() {
        throw new IllegalStateException("Classe utilitária — não deve ser instanciada.");
    }

    /**
     * Verifica se a data informada é válida e não está no futuro.
     *
     * @param data Data a ser validada
     * @return true se for válida, false caso contrário
     */
    public static boolean isDataValida(LocalDate data) {
        if (data == null) {
            return false;
        }
        return !data.isAfter(LocalDate.now());
    }

    /**
     * Verifica se a pessoa tem 18 anos ou mais.
     *
     * @param dataNascimento Data de nascimento do cliente
     * @return true se tiver 18 anos ou mais, false caso contrário
     */
    public static boolean isMaiorDeIdade(LocalDate dataNascimento) {
        if (!isDataValida(dataNascimento)) {
            return false;
        }
        int idade = Period.between(dataNascimento, LocalDate.now()).getYears();
        return idade >= 18;
    }

    /**
     * Valida completamente a data de nascimento do cliente.
     * Lança exceção se inválida.
     */
    public static void validarDataNascimento(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            throw new IllegalArgumentException("Data de nascimento é obrigatória.");
        }
        if (dataNascimento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data de nascimento não pode ser futura.");
        }
        if (!isMaiorDeIdade(dataNascimento)) {
            throw new IllegalArgumentException("O cliente deve ter no mínimo 18 anos.");
        }
    }
}