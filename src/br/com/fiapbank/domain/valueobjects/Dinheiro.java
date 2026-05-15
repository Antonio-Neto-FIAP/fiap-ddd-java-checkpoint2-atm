package br.com.fiapbank.domain.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public class Dinheiro {
    private BigDecimal valor;

    public Dinheiro (BigDecimal valor) {
        this.valor = valor;
    }

    public Dinheiro (Double valor) {
        this.valor = BigDecimal.valueOf(valor);
    }

    public Boolean menorQue(Dinheiro outro) {
        return this.valor.doubleValue() < outro.valor.doubleValue();
    }

    public Boolean maiorQue(Dinheiro outro) {
        return this.valor.doubleValue() > outro.valor.doubleValue();
    }

    public Boolean eNegativo() {
        return this.menorQue(new Dinheiro(BigDecimal.ZERO));
    }

    public Boolean ePositivo() {
        return this.maiorQue(new Dinheiro(BigDecimal.ZERO)) || this.eZero();
    }

    public Boolean eZero() {
        return this.equals(new Dinheiro(BigDecimal.ZERO));   
    }

    public Dinheiro somar(Dinheiro outro) {
        return new Dinheiro(this.valor.add(outro.valor));
    }

    public Dinheiro subtrair(Dinheiro outro) {
        return new Dinheiro(this.valor.subtract(outro.valor));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Dinheiro that = (Dinheiro) o;

        return Objects.equals(valor, that.valor);
    }

    public BigDecimal getValor() {
        return valor;
    }
}
