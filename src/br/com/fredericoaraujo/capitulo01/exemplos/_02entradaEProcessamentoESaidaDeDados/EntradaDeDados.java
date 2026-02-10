package br.com.fredericoaraujo.capitulo01.exemplos._02entradaEProcessamentoESaidaDeDados;

import java.util.Scanner;

public class EntradaDeDados {

    static void main() {
        // Você precisa declarar uma instância de Scanner
        Scanner entrada = new Scanner(System.in);
        System.out.println("Nome: ");
        // E fazer a leitura de entrada de dados
        String nome = entrada.next();
        System.out.println("Idade: ");
        int idade = entrada.nextInt();

        System.out.printf("Nome: %s e idade: %d", nome, idade);
    }
}
