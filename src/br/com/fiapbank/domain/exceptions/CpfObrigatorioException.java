package br.com.fiapbank.domain.exceptions;

public class CpfObrigatorioException extends BaseException {
    public CpfObrigatorioException() {
        super("O CPF do titular é obrigatório.");
    }

}
