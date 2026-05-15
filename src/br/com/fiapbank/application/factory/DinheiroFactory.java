package br.com.fiapbank.application.factory;

import java.math.BigDecimal;

import br.com.fiapbank.domain.valueobjects.Dinheiro;

public class DinheiroFactory {
    public static Dinheiro criarDinheiro(Double valor) {
        return new Dinheiro(valor);
    }

    public static Dinheiro criarDinheiro(BigDecimal valor) {
        return new Dinheiro(valor);
    }
}
