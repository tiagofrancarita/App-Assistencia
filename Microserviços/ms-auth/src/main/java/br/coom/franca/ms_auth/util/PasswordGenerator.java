package br.coom.franca.ms_auth.util;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {

    private static final SecureRandom rnd = new SecureRandom();
    private static final String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String lower = "abcdefghijklmnopqrstuvwxyz";
    private static final String digits = "0123456789";
    private static final String specials = "!@#$%&*()-_=+";
    private static final String all = upper + lower + digits + specials;

    public static String generate(int minLength, int maxLength) {
        int length = minLength + rnd.nextInt(Math.max(1, maxLength - minLength + 1));
        List<Character> pwd = new ArrayList<>();
        pwd.add(randomChar(upper));
        pwd.add(randomChar(lower));
        pwd.add(randomChar(digits));
        pwd.add(randomChar(specials));
        for (int i = 4; i < length; i++) {
            pwd.add(randomChar(all));
        }
        Collections.shuffle(pwd, rnd);
        StringBuilder sb = new StringBuilder();
        for (char c : pwd) sb.append(c);
        return sb.toString();
    }

    private static char randomChar(String src) {
        return src.charAt(rnd.nextInt(src.length()));
    }

}
