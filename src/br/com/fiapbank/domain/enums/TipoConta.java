package br.com.fiapbank.domain.enums;

public enum TipoConta {
    CONTA_POUPANCA("Poupança"),
    CONTA_CORRENTE("Corrente");

    private String nome;

    TipoConta(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
