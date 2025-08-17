package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Contador contador = new Contador();

        while (true) {

            System.out.println("Digite qualquer coisa para novo cálculo ou exit para sair: ");
            String entrada = scanner.next();

            if (entrada.equals("exit")) {
                break;
            }

            System.out.println("Digite o primeiro parâmetro: ");
            contador.setParametroUm(scanner.nextInt());

            System.out.println("Digite o segundo parâmetro: ");
            contador.setParametroDois(scanner.nextInt());

            try {
                System.out.println("O resultado da subtração é: " + contador.contar());
            } catch (ParametrosInvalidosException e) {
                System.out.println("⚠ Erro: " + e.getMessage());
            }
        }

        scanner.close();
    }
}