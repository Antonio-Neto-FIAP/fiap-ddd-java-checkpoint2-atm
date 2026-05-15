package br.com.fiapbank.domain.exceptions;

public class FormatoCpfInvalidoException extends BaseException {
    public FormatoCpfInvalidoException() {
        super("O CPF do titular deve estar no formato XXX.XXX.XXX-XX.");
    }
}
