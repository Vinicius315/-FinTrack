package util;


import java.util.Scanner;

public class Validador {
    
    // NOME ALTERADO PARA valorPositivo
    public static double valorPositivo(Scanner scanner, String mensagem) {
        double valor;
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            try {
                valor = Double.parseDouble(entrada);
                if (valor < 0) {
                    System.out.println("Erro: O valor não pode ser negativo. Tente novamente.");
                } else {
                    return valor;
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número válido (use ponto como separador decimal, ex: 99.90).");
            }
        }
    }
}


