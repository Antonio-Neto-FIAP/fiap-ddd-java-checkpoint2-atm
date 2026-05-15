package br.com.fiapbank.domain.exceptions;

public class ContaNaoEncontradaException extends BaseException {
    public ContaNaoEncontradaException() {
        super("Conta não encontrada.");
    }
}
