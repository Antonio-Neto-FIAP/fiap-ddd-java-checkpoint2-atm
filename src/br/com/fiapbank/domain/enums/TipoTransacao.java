package br.com.fiapbank.domain.enums;

public enum TipoTransacao {
    DEPOSITO("Deposito"),
    SAQUE("Saque"),
    TAXA_SAQUE("Taxa de saque"),
    RENDIMENTO("Rendimento");

    private String nome;
    TipoTransacao(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
