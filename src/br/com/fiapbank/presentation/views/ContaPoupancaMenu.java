package br.com.fiapbank.presentation.views;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import br.com.fiapbank.application.service.ContaService;
import br.com.fiapbank.domain.entity.ContaPoupanca;
import br.com.fiapbank.domain.entity.Transacao;
import br.com.fiapbank.domain.exceptions.OpcaoInvalidaException;
import br.com.fiapbank.domain.exceptions.ValorInvalidoException;
import br.com.fiapbank.util.MenuUtils;

public class ContaPoupancaMenu {

    private Scanner sc;
    private ContaPoupanca conta;
    private ContaService service;

    private Boolean voltar = false;

    public ContaPoupancaMenu(Scanner sc, ContaPoupanca conta, ContaService service) {
        this.sc = sc;
        this.conta = conta;
        this.service = service;
    }

    public void mostrarMenu() {
        while (!voltar) {
            MenuUtils.limparTerminal();

            System.out.printf("=== Bem-vindo %s ===%n", service.getPrimeiroNomeCliente(conta));
            System.out.println("1. Ver informações da conta");
            System.out.println("2. Sacar");
            System.out.println("3. Depositar");
            System.out.println("4. Render juros");
            System.out.println("5. Ver movimentações financeiras");
            System.out.println("6. Sair");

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
                menuInfoConta();
                break;
            case 2:
                MenuUtils.limparTerminal();
                menuSaqueConta();
                break;
            case 3:
                MenuUtils.limparTerminal();
                menuDepositoConta();
                break;
            case 4:
                MenuUtils.limparTerminal();
                menuRenderConta();
                break;
            case 5:
                MenuUtils.limparTerminal();
                menuTransacoesConta();
                break;
            case 6:
                this.voltar = true;
                System.out.println("Saindo da conta...");
                return;
            default:
                throw new OpcaoInvalidaException();
        }   
    }

    private void menuInfoConta() {
        System.out.println("=== Informações da conta ===");
        service.getContaInfo(conta).forEach((key, value) -> {
            System.out.printf("%s: %s%n", key, value);
        });

        this.continuar();
    }


    private void menuSaqueConta() {
        
        Double valor;

        while (true) {
            try {
                System.out.print("Digite o valor para saque (-1 para voltar): ");
                valor = sc.nextDouble();
                sc.nextLine();

                if (valor == -1) {
                    return;
                }

                service.sacar(conta, valor);
                System.out.printf("O saque de R$ %.2f foi realizado com sucesso! %n", valor);
                break;
            } catch (InputMismatchException ex) {
                System.out.println(new ValorInvalidoException().getMessage());
                sc.nextLine();
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }
        
        this.continuar();
    }

    private void menuDepositoConta() {
        
        Double valor;

        while (true) {
            try {
                System.out.print("Digite o valor para depósito (-1 para voltar): ");
                valor = sc.nextDouble();
                sc.nextLine();

                if (valor == -1) {
                    return;
                }

                service.depositar(conta, valor);
                System.out.printf("O depósito de R$ %.2f foi realizado com sucesso! %n", valor);
                break;
            } catch (InputMismatchException ex) {
                System.out.println(new ValorInvalidoException().getMessage());
                sc.nextLine();
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        this.continuar();
    }

    private void menuRenderConta() {

        Integer meses;
        Double valor;

        while (true) {
            try {
                System.out.print("Digite quanto quer investir (-1 para voltar): ");
                valor = sc.nextDouble();
                sc.nextLine();

                if (valor == -1) {
                    return;
                }

                System.out.print("Digite a quantidade de meses para render os juros (-1 para voltar): ");
                meses = sc.nextInt();
                sc.nextLine();

                if (meses == -1) {
                    return;
                }

                service.investir(conta, valor, meses);
                System.out.printf("Se dinheiro rendeu a uma taxa de %.2f%% com sucesso! %n", service.getTaxa(conta) * 100);
                
                break;
            } catch (InputMismatchException ex) {
                System.out.println(new ValorInvalidoException().getMessage());
                sc.nextLine();
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        this.continuar();
    }

    private void menuTransacoesConta() {

        List<Transacao> transacoes = service.getTransacoes(conta);

        System.out.println("=== Movimentações financeiras ===");

        if (transacoes.size() == 0) {
            System.out.println("Nenhuma movimentação financeira encontrada.");
            this.continuar();
            return;
        }

        System.out.printf("%-15s %-15s %-20s%n", "Tipo", "Valor", "Data/Hora");

        transacoes.forEach(transacao -> {
            System.out.printf(
                "%-15s R$ %-12.2f %-20s%n", 
                transacao.getTipoTransacao().getNome(), 
                transacao.getValor().getValor(),
                transacao.getDataHora().toString());
        });

        this.continuar();
    }

    private void continuar() {
        System.out.println("Pressione enter para voltar ao menu anterior...");
        sc.nextLine();
    }
}