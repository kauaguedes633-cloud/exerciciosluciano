package org.atividade;

import java.util.Scanner;

public class ConversorStringParaIntquestaooito {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        String entrada = scanner.nextLine();

        try {
            int numero = Integer.parseInt(entrada);
            System.out.println("Número convertido com sucesso: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Erro: não foi possível fazer a conversão.");
        }

        scanner.close();
    }
}