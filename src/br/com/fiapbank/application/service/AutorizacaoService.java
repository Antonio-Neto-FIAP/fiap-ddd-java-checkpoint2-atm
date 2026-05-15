package br.com.fiapbank.application.service;

import br.com.fiapbank.domain.entity.Conta;
import br.com.fiapbank.domain.exceptions.SenhaIncorretaException;

public class AutorizacaoService {

    private static AutorizacaoService instancia;

    public static AutorizacaoService init() {
        if (instancia == null) {
            instancia = new AutorizacaoService();
        }
        
        return instancia;
    }

    public void autenticar(Conta conta, String senha) {
        if (conta.getContaAcesso().estaBloqueada()) {
            conta.bloquear();
        }

        if (!conta.getContaAcesso().autenticar(senha)) {
            throw new SenhaIncorretaException();
        }

        this.resetTentativas(conta);
    }

    public Integer getTentativasAutenticar(Conta conta) {
        return conta.getContaAcesso().getTentativas();
    }

    public Integer getMaxTentativas(Conta conta) {
        return conta.getContaAcesso().MAX_TENTATIVAS;
    }

    public void resetTentativas(Conta conta) {
        conta.getContaAcesso().resetTentativas();
        conta.ativarConta();
    }
}
