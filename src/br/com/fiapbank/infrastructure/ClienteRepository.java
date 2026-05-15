package br.com.fiapbank.infrastructure;

import java.util.ArrayList;
import java.util.List;

import br.com.fiapbank.domain.entity.Cliente;
import br.com.fiapbank.domain.exceptions.CpfJaCadastradoException;

public class ClienteRepository {

    private static ClienteRepository instancia;
    private List<Cliente> clientes = new ArrayList<>();

    public static ClienteRepository init() {
        if (instancia == null) {
            instancia = new ClienteRepository();
        }

        return instancia;
    }

    public void adicionarCliente(Cliente cliente) {
        
        if (this.existe(cliente)) {
            throw new CpfJaCadastradoException();
        }
        
        this.clientes.add(cliente);
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    private Boolean existe(Cliente cliente) {
        return this.clientes
            .stream()
            .anyMatch(c -> c.equals(cliente));
    }

}
