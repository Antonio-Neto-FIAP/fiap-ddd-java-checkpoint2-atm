package br.com.fiapbank.domain.exceptions;

public class SaqueNegativoException extends BaseException {
    public SaqueNegativoException() {
        super("Não é possível sacar um valor negativo.");
    }
}
