package br.com.fiapbank.domain.exceptions;

public class SenhaIncorretaException extends BaseException {
    public SenhaIncorretaException() {
        super("Senha incorreta.");
    }
}
