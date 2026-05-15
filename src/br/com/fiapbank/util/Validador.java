package br.com.fiapbank.util;

public class Validador {

    private static final String regexNomeCompleto = "^[a-zA-Z]+\\s[a-zA-Z]+(\\s[a-zA-Z]+)*$";;
    private static final String regexCpf = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}";
    private static final String regexSenha = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&._#-])[A-Za-z\\d@$!%*?&._#-]{8,}$";

    public static Boolean validarNomeCompleto(String nomeCompleto) {
        return nomeCompleto.matches(regexNomeCompleto);
    }

    public static Boolean validarCpf(String cpf) {
        return cpf.matches(regexCpf);
    }

    public static Boolean validarSenha(String senha) {
        return senha.matches(regexSenha);
    }
}
