package br.com.fiapbank.application.factory;

import br.com.fiapbank.domain.valueobjects.ContaAcesso;

public class ContaAcessoFactory {
    public static ContaAcesso criarContaAcesso(String senha) {
        return new ContaAcesso(senha);
    }
}
