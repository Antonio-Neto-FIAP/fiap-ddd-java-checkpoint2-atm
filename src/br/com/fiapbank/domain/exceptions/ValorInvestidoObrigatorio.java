package br.com.fiapbank.domain.exceptions;

public class ValorInvestidoObrigatorio extends BaseException {
    public ValorInvestidoObrigatorio() {
        super("O valor do investimento é necessário.");
    }
}
