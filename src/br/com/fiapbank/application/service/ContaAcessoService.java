package br.com.fiapbank.application.service;

import java.util.Optional;

import br.com.fiapbank.application.factory.ContaFactory;
import br.com.fiapbank.application.factory.ClienteFactory;
import br.com.fiapbank.domain.entity.Conta;
import br.com.fiapbank.domain.enums.TipoConta;
import br.com.fiapbank.domain.exceptions.ContaNaoEncontradaException;
import br.com.fiapbank.domain.exceptions.CpfJaCadastradoException;
import br.com.fiapbank.domain.exceptions.FormatoCpfInvalidoException;
import br.com.fiapbank.domain.exceptions.CpfObrigatorioException;
import br.com.fiapbank.domain.exceptions.NomeCompletoObrigatorioException;
import br.com.fiapbank.domain.exceptions.FormatoSenhaInvalidoException;
import br.com.fiapbank.domain.exceptions.SenhaObrigatoriaException;
import br.com.fiapbank.infrastructure.ContaRepository;
import br.com.fiapbank.infrastructure.ClienteRepository;
import br.com.fiapbank.util.Validador;

public class ContaAcessoService {

    private static ContaAcessoService instancia;

    private ClienteRepository clientRepository = ClienteRepository.init();
    private ContaRepository accountRepository = ContaRepository.init();

    public static ContaAcessoService init() {
        if (instancia == null) {
            instancia = new ContaAcessoService();
        }
        return instancia;
    }

    public Conta criarConta(String nomeCompleto, String cpf, String senha, TipoConta tipoConta) {
        nomeCompletoValido(nomeCompleto);
        cpfValido(cpf);
        senhaValido(senha);

        clientRepository.adicionarCliente(ClienteFactory.criarCliente(nomeCompleto, cpf));

        Conta conta = ContaFactory.criarConta(tipoConta, nomeCompleto, cpf, senha);
        accountRepository.adicionarConta(conta);

        return conta;
    }

    public void cpfValido(String cpf) {

        if (cpf == null || cpf.isBlank()) {
            throw new CpfObrigatorioException();
        }

        if (!Validador.validarCpf(cpf)) {
            throw new FormatoCpfInvalidoException();
        }

        if (contaExiste(cpf)) {
            throw new CpfJaCadastradoException();
        }
    }

    public void nomeCompletoValido(String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new NomeCompletoObrigatorioException();
        }

        if (!Validador.validarNomeCompleto(nomeCompleto)) {
            throw new NomeCompletoObrigatorioException();
        }
    }

    public void senhaValido(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new SenhaObrigatoriaException();
        }

        if (!Validador.validarSenha(senha)) {
            throw new FormatoSenhaInvalidoException();
        }
    }

    public Boolean contaExiste(String cpf) {
        Optional<Conta> conta = accountRepository.procurarContaPorCpf(cpf);
        return conta.isPresent();
    }

    public Conta acharConta(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            throw new CpfObrigatorioException();
        }

        if (!contaExiste(cpf)) {
            throw new ContaNaoEncontradaException();
        }

        Optional<Conta> conta = accountRepository.procurarContaPorCpf(cpf);
        return conta.get();
    }
}
