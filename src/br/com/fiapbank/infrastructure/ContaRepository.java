package br.com.fiapbank.infrastructure;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.com.fiapbank.domain.entity.Conta;

public class ContaRepository {

    private static ContaRepository instancia;
    private List<Conta> contas = new ArrayList<>();

    public static ContaRepository init() {
        if (instancia == null) {
            instancia = new ContaRepository();
        }

        return instancia;
    }

    public void adicionarConta(Conta conta) {
        this.contas.add(conta);
    }

    public Optional<Conta> procurarContaPorCpf(String cpf) {
        return this.contas
            .stream()
            .filter(a -> a.getCliente().getCpf().equalsIgnoreCase(cpf))
            .findFirst();
    }

    public List<Conta> getContas() {
        return contas;
    }

}
