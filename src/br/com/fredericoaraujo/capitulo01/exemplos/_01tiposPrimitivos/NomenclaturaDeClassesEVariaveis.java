package br.com.fredericoaraujo.capitulo01.exemplos._01tiposPrimitivos;

public class NomenclaturaDeClassesEVariaveis {
    static void main() {
        // Em Java seguimos o padrão CamelCase
        // Classes começam com letras maiúsculas. Ex.: Calculadora ...
        // Variáveis e métodos começam com letras minúsculas. Ex.: nome, calcular() ...
        String nome = "João";
        short nota = 10;
        float altura = 1.82f;
        double mediaBimestral = 7.75D;

        // Se houver um segundo nome sempre começará com Letras Maiúsculas. Ex.: nomeCompleto, calcularTaxa,
        // CalculadoraCientifica
        String nomeCompleto = "João da Silva";

        // se for uma constante, será sempre com LETRAS_MAIUSCULAS, caso tenha um segundo nome será separado com sublinhado (_)
        // Ex.: PI, LETRAS_MAIUSCULAS

        float PI = 3.1514f;
        String EST = "Leste";
        String WEST = "Oeste";
        String PORTUGUES_BRASILEIRO = "pt-BR";

    }
}
