package br.com.fiapbank.domain.exceptions;

public class OpcaoInvalidaException extends BaseException {
    public OpcaoInvalidaException() {
        super("Opção inválida. Tente novamente.");
    }
}
