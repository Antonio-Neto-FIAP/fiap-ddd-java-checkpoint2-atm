package br.com.fiapbank.domain.exceptions;

public class InvestirValorNegativoException extends BaseException {
    public InvestirValorNegativoException() {
        super("O valor do investimento não pode ser negativo.");
    }
}
