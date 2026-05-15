package br.com.fiapbank.presentation;

import java.util.InputMismatchException;
import java.util.Scanner;

import br.com.fiapbank.application.service.ContaAcessoService;
import br.com.fiapbank.application.service.ContaService;
import br.com.fiapbank.application.service.AutorizacaoService;
import br.com.fiapbank.domain.entity.Conta;
import br.com.fiapbank.domain.entity.ContaCorrente;
import br.com.fiapbank.domain.entity.ContaPoupanca;
import br.com.fiapbank.domain.enums.TipoConta;
import br.com.fiapbank.domain.exceptions.OpcaoInvalidaException;
import br.com.fiapbank.presentation.views.ContaCorrenteMenu;
import br.com.fiapbank.presentation.views.ContaPoupancaMenu;
import br.com.fiapbank.util.MenuUtils;

public class Menu {

    private static Menu instancia;

    private ContaAcessoService contaAcessoService = ContaAcessoService.init();
    private AutorizacaoService autorizacaoService = AutorizacaoService.init();
    private ContaService contaService = ContaService.init();

    private Scanner sc = new Scanner(System.in);

    public static Menu init() {
        if (instancia == null) {
            instancia = new Menu();
        }

        return instancia;
    }

    public void mostrarMenu() {
        while (true) {
            MenuUtils.limparTerminal();

            System.out.println("=== Bem-vindo ao FIAP Bank ===");
            System.out.println("1. Criar conta");
            System.out.println("2. Acessar conta");
            System.out.println("3. Sair");

            System.out.print("Escolha uma opção: ");

            try{
                Integer opcao = sc.nextInt();
                sc.nextLine();

                this.gerenciarOpcao(opcao);

            } catch (InputMismatchException ex) {
                System.out.println(new OpcaoInvalidaException().getMessage());
                sc.nextLine();
                MenuUtils.limparTerminal(1000);
            } catch (OpcaoInvalidaException ex) {
                System.out.println(ex.getMessage());
                MenuUtils.limparTerminal(1000);
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            } 
        }
    }

    private void gerenciarOpcao(Integer opcao) {
        switch (opcao) {
            case 1:
                MenuUtils.limparTerminal();
                this.menuCriarConta();
                break;
            case 2:
                MenuUtils.limparTerminal();
                this.menuLoginConta();
                break;
            case 3:
                System.out.println("Obrigado por usar o FIAP Bank!");
                System.exit(0);
            default:
                throw new OpcaoInvalidaException();
        }
    }

    private void menuCriarConta() {

        TipoConta tipoConta = null;
        String cpf = null;
        String nomeCompleto = null;
        String senha = null;

        System.out.println("=== Criar conta ===");

        while (tipoConta == null) {

            System.out.println("Qual tipo de conta deseja criar? (3 para voltar)");
            System.out.println("1. Conta Corrente");
            System.out.println("2. Conta Poupança");
            System.out.println("3. Voltar");

            System.out.print("Escolha uma opção: ");

            try {
                Integer opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        tipoConta = TipoConta.CONTA_CORRENTE;
                        break;
                    case 2:
                        tipoConta = TipoConta.CONTA_POUPANCA;
                        break;
                    case 3:
                        return;
                    default:
                        throw new OpcaoInvalidaException();
                }
            } catch (InputMismatchException ex) {
                System.out.println(new OpcaoInvalidaException().getMessage());
                sc.nextLine();
                MenuUtils.limparTerminal(1000);
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
                MenuUtils.limparTerminal(1000);
            }
        }

        while (true) {
            System.out.print("Digite seu CPF (V para voltar): ");
            cpf = sc.nextLine();

            if (cpf.equalsIgnoreCase("V")) {
                return;
            }

            try {
                contaAcessoService.cpfValido(cpf);
                break;
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        while (true) {
            System.out.print("Digite seu nome completo (V para voltar): ");
            nomeCompleto = sc.nextLine();

            if (nomeCompleto.equalsIgnoreCase("V")) {
                return;
            }

            try {
                contaAcessoService.nomeCompletoValido(nomeCompleto);
                break;
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        while (true) {
            System.out.print("Digite sua senha de acesso (V para voltar): ");
            senha = sc.nextLine();

            if (senha.equalsIgnoreCase("V")) {
                return;
            }

            try {
                contaAcessoService.senhaValido(senha);
                break;
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        contaAcessoService.criarConta(nomeCompleto, cpf, senha, tipoConta);
        System.out.printf("Conta %s criada com sucesso!%n", tipoConta.getNome());
    }

    private void menuLoginConta() {
        
        String cpf = null;
        String senha = null;
        
        Conta conta = null;

        System.out.println("=== Acessar conta ===");

        while (true) {
            System.out.print("Digite seu CPF (V para voltar): ");
            cpf = sc.nextLine();

            if (cpf.equalsIgnoreCase("V")) {
                return;
            }

            try {
                conta = contaAcessoService.acharConta(cpf);
                break;
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        while (true) {
            System.out.print("Digite sua senha de acesso (V para voltar): ");
            senha = sc.nextLine();

            if (senha.equalsIgnoreCase("V")) {
                return;
            }

            try {
                autorizacaoService.autenticar(conta, senha);
                System.out.println("Login realizado com sucesso!");

                if (conta instanceof ContaCorrente) {
                    new ContaCorrenteMenu(sc, (ContaCorrente) conta, contaService).mostraMenu();
                }
                
                if (conta instanceof ContaPoupanca) {
                    new ContaPoupancaMenu(sc, (ContaPoupanca) conta, contaService).mostrarMenu();
                }

                break;
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }   
}
