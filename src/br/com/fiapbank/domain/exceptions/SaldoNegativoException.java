package br.com.fiapbank.domain.exceptions;

public class SaldoNegativoException extends BaseException {
    public SaldoNegativoException() {
        super("Não é possível realizar a operação. Você está negativado.");
    }
}
