package br.com.fiapbank.domain.exceptions;

public class NomeCompletoObrigatorioException extends BaseException {
    public NomeCompletoObrigatorioException() {
        super("O nome completo do titular é obrigatório.");
    }
}
