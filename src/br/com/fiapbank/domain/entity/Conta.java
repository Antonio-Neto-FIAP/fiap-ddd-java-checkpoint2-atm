package br.com.fiapbank.domain.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.com.fiapbank.domain.enums.ContaStatus;
import br.com.fiapbank.domain.enums.TipoConta;
import br.com.fiapbank.domain.enums.TipoTransacao;
import br.com.fiapbank.domain.exceptions.SaldoInsuficienteException;
import br.com.fiapbank.domain.exceptions.SaldoNegativoException;
import br.com.fiapbank.domain.exceptions.ClienteObrigatorioException;
import br.com.fiapbank.domain.exceptions.DepositoNegativoException;
import br.com.fiapbank.domain.exceptions.SaqueNegativoException;
import br.com.fiapbank.domain.exceptions.SenhaObrigatoriaException;
import br.com.fiapbank.domain.valueobjects.ContaAcesso;
import br.com.fiapbank.domain.valueobjects.Dinheiro;

public abstract class Conta extends BaseEntity {

    protected Cliente cliente;
    protected Dinheiro saldo;
    protected Double taxa;
    protected ContaStatus status;
    protected LocalDate abertoEm;
    protected ContaAcesso contaAcesso;
    protected List<Transacao> transacoes;

    public Conta(Cliente cliente, ContaAcesso contaAcesso, Double taxa) {
        super();

        if (cliente == null) {
            throw new ClienteObrigatorioException();
        }

        if (contaAcesso == null) {
            throw new SenhaObrigatoriaException();
        }
        
        this.cliente = cliente;
        this.saldo = new Dinheiro(BigDecimal.ZERO);
        this.taxa = taxa;
        this.contaAcesso = contaAcesso;

        this.abertoEm = LocalDate.now();
        this.transacoes = new ArrayList<>();
        this.status = ContaStatus.ATIVA;
    }

    public void realizarSaque(Dinheiro valor) {

        if (valor.eNegativo()) {
            throw new SaqueNegativoException();
        }

        if (this.saldo.eNegativo()) {
            throw new SaldoNegativoException();
        }

        if (valor.maiorQue(this.saldo)) {
            throw new SaldoInsuficienteException();
        }

        this.sacar(valor);
        this.registrarTransacao(valor, TipoTransacao.SAQUE);

        this.aplicarRegraTaxa();
    }

    public void realizarDeposito(Dinheiro valor) {

        if (valor.eNegativo()) {
            throw new DepositoNegativoException();
        }

        this.depositar(valor);
        this.registrarTransacao(valor, TipoTransacao.DEPOSITO);
    }

    protected abstract void aplicarRegraTaxa();
    public abstract TipoConta getTipoConta();

    private void sacar(Dinheiro valor) {
        this.saldo = this.saldo.subtrair(valor);
    }

    private void depositar(Dinheiro valor) {
        this.saldo = this.saldo.somar(valor);
    }

    public void bloquear() {
        this.status = ContaStatus.BLOQUEADA;
    }

    public void ativarConta() {
        this.status = ContaStatus.ATIVA;
    }

    public void fecharConta() {
        this.status = ContaStatus.FECHADA;
    }

    public ContaAcesso getContaAcesso() {
        return contaAcesso;
    }

    protected void registrarTransacao(Dinheiro valor, TipoTransacao tipoTransacao) {
        this.transacoes.add(new Transacao(valor, tipoTransacao));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Conta that = (Conta) o;

        return this.getId().equals(that.getId());
    }

    public Dinheiro getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getAbertoEm() {
        return abertoEm;
    }

    public ContaStatus getStatus() {
        return status;
    }

    public Double getTaxa() {
        return taxa;
    }

    public List<Transacao> getTransacoes() {
        return transacoes;
    }
}
