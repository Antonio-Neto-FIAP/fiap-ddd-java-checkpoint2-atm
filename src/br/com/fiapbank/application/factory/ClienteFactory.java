package br.com.fiapbank.application.factory;

import br.com.fiapbank.domain.entity.Cliente;

public class ClienteFactory {
    public static Cliente criarCliente(String nomeCompleto, String cpf) {
        return new Cliente(nomeCompleto, cpf);
    }
}
