package br.com.fiapbank.domain.exceptions;

public class SaldoInsuficienteException extends BaseException {
    public SaldoInsuficienteException() {
        super("Saldo insuficiente.");
    }
}
