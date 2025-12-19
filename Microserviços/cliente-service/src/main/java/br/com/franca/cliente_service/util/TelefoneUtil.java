package br.com.franca.cliente_service.util;

import java.util.regex.Pattern;

public class TelefoneUtil {

    private static final Pattern TELEFONE_PATTERN = Pattern.compile("^\\d{10,11}$");

    public static boolean isTelefoneValido(String telefone) {
        if (telefone == null) return false;
        telefone = telefone.replaceAll("\\D", ""); // Remove caracteres não numéricos
        return TELEFONE_PATTERN.matcher(telefone).matches();
    }

}
