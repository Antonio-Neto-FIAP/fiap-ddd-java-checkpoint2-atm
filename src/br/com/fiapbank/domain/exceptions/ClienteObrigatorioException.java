package br.com.fiapbank.domain.exceptions;

public class ClienteObrigatorioException extends BaseException {
    public ClienteObrigatorioException() {
        super("Não é possível abrir uma conta, sem um cliente.");
    }

}
