package main;


import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import exception.SaldoInsuficiente;
import model.Despesa;
import model.Receita;
import model.Transacao;
import util.Validador;

public class FinTrackMain {

    // Lista polimórfica que armazena tanto Receitas quanto Despesas
    private static List<Transacao> transacoes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("Encerrando o FinTrack. Até logo!");
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== FINTRACK - CONTROLE FINANCEIRO =====");
        System.out.println("1. Adicionar Receita");
        System.out.println("2. Adicionar Despesa");
        System.out.println("3. Listar todas as Transações");
        System.out.println("4. Exibir Saldo Atual");
        System.out.println("5. Remover Transação (por índice)");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        int opcao = -1;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Opção inválida. Digite um número.");
        }
        return opcao;
    }

    private static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                adicionarReceita();
                break;
            case 2:
                adicionarDespesa();
                break;
            case 3:
                listarTransacoes();
                break;
            case 4:
                exibirSaldo();
                break;
            case 5:
                removerTransacao();
                break;
            case 0:
                // Sair
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }
    }

    private static void adicionarReceita() {
        System.out.println("\n--- Nova Receita ---");
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        double valor = Validador.valorPositivo(scanner, "Valor (R$): ");

        LocalDate data = lerData();

        Receita receita = new Receita(descricao, valor, data);
        transacoes.add(receita);
        System.out.println("Receita adicionada com sucesso!");
    }

    private static void adicionarDespesa() {
        System.out.println("\n--- Nova Despesa ---");
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        double valor = Validador.valorPositivo(scanner, "Valor (R$): ");

        // --- Exceção: Verificar saldo antes de adicionar ---
        double saldoAtual = calcularSaldo();
        if (valor > saldoAtual) {
            try {
                // Lançando a exceção personalizada
                throw new SaldoInsuficiente("Saldo insuficiente! Saldo atual: R$ " + String.format("%.2f", saldoAtual) + ", Despesa: R$ " + String.format("%.2f", valor));
            } catch (SaldoInsuficiente e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println("Deseja continuar mesmo assim? (s/N): ");
                String resposta = scanner.nextLine();
                if (!resposta.equalsIgnoreCase("s")) {
                    System.out.println("Operação cancelada.");
                    return; // Sai do método sem adicionar a despesa
                }
            }
        }

        LocalDate data = lerData();

        Despesa despesa = new Despesa(descricao, valor, data);
        transacoes.add(despesa);
        System.out.println("Despesa adicionada com sucesso!");
    }

    private static LocalDate lerData() {
        LocalDate data = LocalDate.now(); // Padrão é a data de hoje
        System.out.print("Data (AAAA-MM-DD) ou pressione Enter para hoje: ");
        String dataStr = scanner.nextLine();
        if (!dataStr.trim().isEmpty()) {
            try {
                data = LocalDate.parse(dataStr);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de data inválido. Usando data atual: " + data);
            }
        }
        return data;
    }

    private static void listarTransacoes() {
        System.out.println("\n--- Lista de Transações ---");
        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transação cadastrada.");
        } else {
            for (int i = 0; i < transacoes.size(); i++) {
                System.out.println(i + " - " + transacoes.get(i));
            }
        }
    }

    private static void exibirSaldo() {
        double saldo = calcularSaldo();
        System.out.println("\n--- Saldo Atual ---");
        System.out.printf("R$ %.2f%n", saldo);
    }

    private static double calcularSaldo() {
        double totalReceitas = 0.0;
        double totalDespesas = 0.0;

        for (Transacao t : transacoes) {
            if (t instanceof Receita) {
                totalReceitas += t.getValor();
            } else if (t instanceof Despesa) {
                totalDespesas += t.getValor();
            }
        }
        return totalReceitas - totalDespesas;
    }

    private static void removerTransacao() {
        listarTransacoes();
        if (transacoes.isEmpty()) {
            return;
        }

        System.out.print("Digite o índice da transação a remover: ");
        try {
            int indice = Integer.parseInt(scanner.nextLine());
            if (indice >= 0 && indice < transacoes.size()) {
                Transacao removida = transacoes.remove(indice);
                System.out.println("Transação removida: " + removida.getDescricao());
            } else {
                System.out.println("Índice inválido.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Digite um número válido.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro: Índice fora dos limites da lista.");
        }
    }
}