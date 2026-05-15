package br.com.fiapbank.application.service;

import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;

import br.com.fiapbank.application.factory.DinheiroFactory;
import br.com.fiapbank.domain.entity.Conta;
import br.com.fiapbank.domain.entity.ContaPoupanca;
import br.com.fiapbank.domain.entity.Transacao;
import br.com.fiapbank.domain.valueobjects.Dinheiro;

public class ContaService {

    private static ContaService instancia;

    public static ContaService init() {
        if (instancia == null) {
            instancia = new ContaService();
        }

        return instancia;
    }

    public String getPrimeiroNomeCliente(Conta conta) {
        return conta.getCliente().getPrimeiroNome();
    }

    public HashMap<String, String> getContaInfo(Conta conta) {
        HashMap<String, String> info = new HashMap<>();

        info.put("Tipo da conta", conta.getTipoConta().getNome());
        info.put("Id da conta", conta.getId().toString());
        info.put("Status da conta", conta.getStatus().getNome());
        info.put("Data de abertura", conta.getCriadoEm().toString());
        info.put("Titular", conta.getCliente().getNomeCompleto());
        info.put("CPF do titular", conta.getCliente().getCpf());
        info.put("Saldo", "R$ " + conta.getSaldo().getValor().setScale(2, RoundingMode.HALF_UP).toString());

        return info;
    }

    public void sacar(Conta conta, Double valor) {
        conta.realizarSaque(DinheiroFactory.criarDinheiro(valor));
    }

    public void depositar(Conta conta, Double valor) {
        conta.realizarDeposito(DinheiroFactory.criarDinheiro(valor));
    }

    public void investir(ContaPoupanca conta, Double valor, Integer meses) {
        conta.investir(DinheiroFactory.criarDinheiro(valor), meses);
    }

    public Dinheiro getSaldo(Conta conta) {
        return conta.getSaldo();
    }

    public Double getTaxa(Conta conta) {
        return conta.getTaxa();
    }

    public List<Transacao> getTransacoes(Conta conta) {
        return conta.getTransacoes();
    }
}
