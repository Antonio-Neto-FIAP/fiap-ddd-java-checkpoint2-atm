package br.com.fiapbank.domain.entity;

import java.math.BigDecimal;
import java.math.RoundingMode;

import br.com.fiapbank.domain.enums.TipoConta;
import br.com.fiapbank.domain.enums.TipoTransacao;
import br.com.fiapbank.domain.exceptions.SaldoInsuficienteException;
import br.com.fiapbank.domain.exceptions.InvestirValorNegativoException;
import br.com.fiapbank.domain.exceptions.ValorInvestidoObrigatorio;
import br.com.fiapbank.domain.exceptions.MesesInvalidoException;
import br.com.fiapbank.domain.valueobjects.ContaAcesso;
import br.com.fiapbank.domain.valueobjects.Dinheiro;

public class ContaPoupanca extends Conta {

    private static final Double TAXA_RENDIMENTO = 0.01;

    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso) {
        super(cliente, contaAcesso, TAXA_RENDIMENTO);
    }

    @Override
    protected void aplicarRegraTaxa() {
        /*
            Não aplica regra de taxa, pois conta poupança não possui taxa de saque
            Possui investimento
        */
    }

    @Override
    public TipoConta getTipoConta() {
        return TipoConta.CONTA_POUPANCA;
    }

    public void investir(Dinheiro valor, Integer meses) {

        if (valor == null) {
            throw new ValorInvestidoObrigatorio();
        }

        if (valor.eNegativo()) {
            throw new InvestirValorNegativoException();
        }

        if (valor.maiorQue(this.saldo)) {
            throw new SaldoInsuficienteException();
        }

        if (meses <= 0) {
            throw new MesesInvalidoException();
        }

        BigDecimal valorInvestido = valor.getValor();
        BigDecimal valorOriginal = valor.getValor();

        BigDecimal taxaMensal = BigDecimal.valueOf(TAXA_RENDIMENTO);

        for (int mes = 1; mes <= meses; mes++) {

            BigDecimal rendimento = valorInvestido
                    .multiply(taxaMensal)
                    .setScale(2, RoundingMode.HALF_EVEN);

            valorInvestido = valorInvestido.add(rendimento);
        }

        BigDecimal rendimentoTotal = valorInvestido.subtract(valorOriginal);

        this.saldo = this.saldo.somar(new Dinheiro(rendimentoTotal));

        this.registrarTransacao(
            new Dinheiro(rendimentoTotal),
            TipoTransacao.RENDIMENTO
        );
    }

}
