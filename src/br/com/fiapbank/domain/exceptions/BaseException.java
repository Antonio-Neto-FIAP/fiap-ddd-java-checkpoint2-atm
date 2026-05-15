package br.com.fiapbank.domain.exceptions;

import br.com.fiapbank.domain.enums.Cor;

public class BaseException extends RuntimeException {
    public BaseException(String message) {
        super(Cor.VERMELHO.getCodigo() + message + Cor.RESET.getCodigo());
    }
}
