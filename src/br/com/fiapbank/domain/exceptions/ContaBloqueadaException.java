package br.com.fiapbank.domain.exceptions;

public class ContaBloqueadaException extends BaseException {
    public ContaBloqueadaException() {
        super("A conta está bloqueada. Entre em contato com o banco para mais informações.");
    }
}
