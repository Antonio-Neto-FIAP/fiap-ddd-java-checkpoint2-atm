package br.com.fiapbank.domain.entity;

import java.math.BigDecimal;

import br.com.fiapbank.domain.enums.TipoConta;
import br.com.fiapbank.domain.enums.TipoTransacao;
import br.com.fiapbank.domain.valueobjects.ContaAcesso;
import br.com.fiapbank.domain.valueobjects.Dinheiro;

public class ContaCorrente extends Conta {

    private static final Double TAXA_SAQUE = 25.0;

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso) {
        super(cliente, contaAcesso, TAXA_SAQUE);
    }

    @Override
    protected void aplicarRegraTaxa() {
        Dinheiro valor = new Dinheiro(BigDecimal.valueOf(this.taxa));

        this.saldo = this.saldo.subtrair(valor);
        this.registrarTransacao(valor, TipoTransacao.TAXA_SAQUE);
    }

    @Override
    public TipoConta getTipoConta() {
        return TipoConta.CONTA_CORRENTE;
    }
}
