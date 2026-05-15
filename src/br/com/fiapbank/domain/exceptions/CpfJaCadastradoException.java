package br.com.fiapbank.domain.exceptions;

public class CpfJaCadastradoException extends BaseException {
    public CpfJaCadastradoException() {
        super("Já existe uma conta associada a esse CPF.");
    }
}
