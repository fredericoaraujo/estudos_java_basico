package br.com.fredericoaraujo.capitulo01.exemplos._02entradaEProcessamentoESaidaDeDados;

public class SaidaDeDados {
    static void main() {
        // Métodos para imprimir em tela:
        // print -> imprime tudo na mesma linha,
        // println -> imprime e depois quebra a linha e
        // printf ->  imprime formatado com argumentos
        //    (%d -> inteiro, %f ponto flutuante, %s -> string, %n -> querbra de linha

        // O comando System.out.print(<<dados>>); são apresentados na tela sem quebra de linha
        System.out.print("imprime ");
        System.out.print("tudo ");
        System.out.print("na ");
        System.out.print("mesma ");
        System.out.print("linha\n");


        // O comando System.out.println(<<dados>>); são apresentados na tela com quebra de linha
        System.out.println("Bom dia!");


        // O comando System.out.printf(<<string formatada>>, <<dados>>); são apresentados na tela sem quebra de linha
        // a quantiadade de argumentos deve corresponder a quantiadade de itens apresentados
        System.out.printf("Nome: %s, idade %d, peso: %.2f %nNova linha", "Maria", 25, 73.251);
    }
}
