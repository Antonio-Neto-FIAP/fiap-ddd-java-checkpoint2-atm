package br.com.fiapbank.domain.exceptions;

public class DepositoNegativoException extends BaseException {
    public DepositoNegativoException() {
        super("Não é possível depositar um valor negativo.");
    }
}
