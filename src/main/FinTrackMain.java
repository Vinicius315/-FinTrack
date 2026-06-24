package main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import exception.SaldoInsuficiente;
import model.Despesa;
import model.Receita;
import model.Transacao;
import util.Validador;
import dao.TransacaoDAO; // Importação do nosso DAO

public class FinTrackMain {

    private static TransacaoDAO dao = new TransacaoDAO();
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
        System.out.println("5. Remover Transação (por ID do banco)");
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
        
        dao.salvar(receita);
    }

    private static void adicionarDespesa() {
        System.out.println("\n--- Nova Despesa ---");
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        double valor = Validador.valorPositivo(scanner, "Valor (R$): ");

        // O cálculo do saldo agora busca os valores direto do banco de dados
        double saldoAtual = calcularSaldo();
        if (valor > saldoAtual) {
            try {
                throw new SaldoInsuficiente("Saldo insuficiente! Saldo atual: R$ " + String.format("%.2f", saldoAtual) + ", Despesa: R$ " + String.format("%.2f", valor));
            } catch (SaldoInsuficiente e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println("Deseja continuar mesmo assim? (s/N): ");
                String resposta = scanner.nextLine();
                if (!resposta.equalsIgnoreCase("s")) {
                    System.out.println("Operação cancelada.");
                    return; 
                }
            }
        }

        LocalDate data = lerData();

        Despesa despesa = new Despesa(descricao, valor, data);
        
        dao.salvar(despesa);
    }

    private static LocalDate lerData() {
        LocalDate data = LocalDate.now(); 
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
        System.out.println("\n--- Lista de Transações (Banco de Dados) ---");
        // BUSCA A LISTA DO BANCO DE DADOS EM VEZ DA MEMÓRIA RAM
        List<Transacao> transacoesBanco = dao.listarTodos();
        
        if (transacoesBanco.isEmpty()) {
            System.out.println("Nenhuma transação cadastrada no banco.");
        } else {
            for (Transacao t : transacoesBanco) {
                System.out.println(t); // Vai usar o toString com ID que configuramos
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

        // BUSCA AS TRANSAÇÕES DO BANCO PARA CALCULAR O SALDO REAL
        List<Transacao> transacoesBanco = dao.listarTodos();
        for (Transacao t : transacoesBanco) {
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
        
        List<Transacao> transacoesBanco = dao.listarTodos();
        if (transacoesBanco.isEmpty()) {
            return;
        }

        System.out.print("Digite o ID da transação que deseja remover do banco: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            
            // CHAMA O DAO PARA DELETAR PELO ID NO MYSQL
            dao.deletar(id);
            
        } catch (NumberFormatException e) {
            System.out.println("Erro: Digite um número de ID válido.");
        }
    }
}