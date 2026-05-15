package br.com.fiapbank.domain.enums;

public enum Cor {

    RESET("\u001B[0m"),
    VERMELHO("\u001B[31m"),
    VERDE("\u001B[32m"),
    AMARELO("\u001B[33m"),
    AZUL("\u001B[34m");

    private String codigo;
    Cor(String code) {
        this.codigo = code;
    }

    public String getCodigo() {
        return codigo;
    }
}
