package br.com.fiapbank.domain.exceptions;

public class TipoContaInvalidoException extends BaseException {
    public TipoContaInvalidoException() {
        super("Só é possível criar conta corrente ou conta poupança.");
    }
}
