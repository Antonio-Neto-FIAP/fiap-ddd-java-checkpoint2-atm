package br.com.fiapbank.domain.exceptions;

public class FormatoSenhaInvalidoException extends BaseException {
    public FormatoSenhaInvalidoException() {
        super("A senha deve conter no mínimo 8 caracteres, incluindo letras maiúsculas, minúsculas, caracteres especiais e números.");
    }
}
