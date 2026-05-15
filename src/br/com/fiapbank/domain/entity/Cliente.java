package br.com.fiapbank.domain.entity;

import br.com.fiapbank.domain.exceptions.FormatoCpfInvalidoException;
import br.com.fiapbank.domain.exceptions.CpfObrigatorioException;
import br.com.fiapbank.domain.exceptions.NomeCompletoObrigatorioException;
import br.com.fiapbank.util.Validador;

public class Cliente extends BaseEntity {

    private String nomeCompleto;
    private String cpf;

    public Cliente(String nomeCompleto, String cpf) {
        super();
        
        if (nomeCompleto == null || nomeCompleto.trim().isBlank()) {
            throw new NomeCompletoObrigatorioException();
        }

        if (cpf == null || cpf.trim().isBlank()) {
            throw new CpfObrigatorioException();
        }

        if (!Validador.validarCpf(cpf)) {
            throw new FormatoCpfInvalidoException();
        }

        nomeCompleto = nomeCompleto.trim();
        if (!Validador.validarNomeCompleto(nomeCompleto)) {
            throw new NomeCompletoObrigatorioException();
        }

        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
    }

    public String getPrimeiroNome() {
        return nomeCompleto.split(" ")[0];
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getCpf() {
        return cpf;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Cliente that = (Cliente) o;

        return this.getCpf().equals(that.getCpf());
    }

}
