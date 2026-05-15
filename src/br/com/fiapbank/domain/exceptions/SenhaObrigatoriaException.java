package br.com.fiapbank.domain.exceptions;

public class SenhaObrigatoriaException extends BaseException {
    public SenhaObrigatoriaException() {
        super("A senha de acesso é obrigatória.");
    }
}
