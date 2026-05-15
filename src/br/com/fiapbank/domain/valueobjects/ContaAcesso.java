package br.com.fiapbank.domain.valueobjects;

import br.com.fiapbank.domain.exceptions.ContaBloqueadaException;
import br.com.fiapbank.domain.exceptions.FormatoSenhaInvalidoException;
import br.com.fiapbank.domain.exceptions.SenhaObrigatoriaException;
import br.com.fiapbank.util.Validador;

public class ContaAcesso {

    public final Integer MAX_TENTATIVAS = 3;

    private String senha;
    private Integer tentativas;
    private Boolean bloqueada;

    public ContaAcesso(String senha) {
        if (senha == null || senha.isEmpty()) {
            throw new SenhaObrigatoriaException();
        }

        if (!senhaValida(senha)) {
            throw new FormatoSenhaInvalidoException();
        }

        this.senha = senha;
        this.tentativas = 0;
        this.bloqueada = false;
    }

    public Boolean autenticar(String senha) {

        if (estaBloqueada()) {
            throw new ContaBloqueadaException();
        }
        
        if (this.senha.equals(senha)) return true;
        
        this.tentativas += 1;
        if (tentativas == MAX_TENTATIVAS) {
            bloquear();
            throw new ContaBloqueadaException();
        }
        return false;
    }

    public void resetTentativas() {
        tentativas = 0;
        bloqueada = false;
    }

    private Boolean senhaValida(String senha) {
        return Validador.validarSenha(senha);
    }

    private void bloquear() {
        bloqueada = true;
    }

    public Boolean estaBloqueada() {
        return bloqueada;
    }

    public Integer getTentativas() {
        return tentativas;
    }

}
