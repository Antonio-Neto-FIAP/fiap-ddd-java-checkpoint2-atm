package br.com.fiapbank.domain.exceptions;

public class ValorInvalidoException extends BaseException {
    public ValorInvalidoException() {
        super("Valor inválido. Por favor, insira um valor válido.");
    }
}
