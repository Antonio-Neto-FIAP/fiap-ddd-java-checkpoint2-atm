package br.com.fiapbank.domain.entity;

import java.time.LocalDateTime;

import br.com.fiapbank.domain.enums.TipoTransacao;
import br.com.fiapbank.domain.valueobjects.Dinheiro;

public class Transacao extends BaseEntity {

    private Dinheiro valor;
    private LocalDateTime dataHora;
    private TipoTransacao tipoTransacao;

    public Transacao(Dinheiro valor, TipoTransacao tipoTransacao) {
        super();
        
        this.valor = valor;
        this.dataHora = LocalDateTime.now();
        this.tipoTransacao = tipoTransacao;
    }

    public Dinheiro getValor() {
        return valor;
    }

    public TipoTransacao getTipoTransacao() {
        return tipoTransacao;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Transacao that = (Transacao) o;

        return this.getId().equals(that.getId());
    }

}
