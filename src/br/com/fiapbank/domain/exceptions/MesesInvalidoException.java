package br.com.fiapbank.domain.exceptions;

public class MesesInvalidoException extends BaseException {
    public MesesInvalidoException() {
        super("A quantidade de meses deve ser maior que zero.");
    }
}
