package br.com.fiapbank.domain.enums;

public enum ContaStatus {
    ATIVA("Ativa"),
    BLOQUEADA("Bloqueada"),
    FECHADA("Encerrada");

    private String nome;
    ContaStatus(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
