package br.com.fiapbank.application.factory;

import br.com.fiapbank.domain.entity.Conta;
import br.com.fiapbank.domain.entity.ContaCorrente;
import br.com.fiapbank.domain.entity.Cliente;
import br.com.fiapbank.domain.entity.ContaPoupanca;
import br.com.fiapbank.domain.enums.TipoConta;
import br.com.fiapbank.domain.exceptions.TipoContaInvalidoException;
import br.com.fiapbank.domain.valueobjects.ContaAcesso;

public class ContaFactory {

    public static Conta criarConta(TipoConta tipoConta, String nomeCompleto, String cpf, String senha) {
        
        Cliente cliente = ClienteFactory.criarCliente(nomeCompleto, cpf);
        ContaAcesso contaAcesso = ContaAcessoFactory.criarContaAcesso(senha);
        
        switch (tipoConta) {
            case CONTA_POUPANCA:
                return criarContaPoupanca(cliente, contaAcesso);
            
            case CONTA_CORRENTE:
                return criarContaCorrente(cliente, contaAcesso);
            default:
                throw new TipoContaInvalidoException();
        }
    }

    private static ContaPoupanca criarContaPoupanca(Cliente cliente, ContaAcesso contaAcesso) {
        return new ContaPoupanca(cliente, contaAcesso);
    }

    private static ContaCorrente criarContaCorrente(Cliente cliente, ContaAcesso contaAcesso) {
        return new ContaCorrente(cliente, contaAcesso);
    }

}
