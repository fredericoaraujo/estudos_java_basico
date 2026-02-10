package br.com.fredericoaraujo.capitulo01.exemplos._01tiposPrimitivos;

public class VariaveisETiposPrimitivos {
    static void main() {
//        Declaração de variáveis: <tipo> <nome> = valor;
//        Tipos primitivos:
//        • Números inteiros: byte, short, int, long
//        • Números com ponto flutuante: float, double
//        • Valor verdade: boolean
//        • Um caractere Unicode: char

        // Numéricos Inteiros
        byte menorInteiro = 123; // Tamanho: 8 bits | Valores: -128 a 127 | Valor padrão: 0
        short inteiroCurto = 12345; // Tamanho: 16 bits | Valores: -32768 a 32767 | Valor padrão: 0
        int inteiroNormal = 1234567890; // Tamanho: 32 bits | Valores: -2147483648 a 2147483647 | Valor padrão: 0
        long inteiroLongo = 1234567890123456789L; // Tamanho: 64 bits | Valores: -9223372036854770000 a 9223372036854770000 | Valor padrão: 0L

        System.out.println(menorInteiro);
        System.out.println(inteiroCurto);
        System.out.println(inteiroNormal);
        System.out.println(inteiroLongo);

        // Numéricos ponto flutuante
        // float => Tamanho: 32 bits | Valores: -1,4024E-37 a 3,4028E+38 | Valor padrão: 0.0f
        float pontoFlutuanteNormal = 123456789012345678901234567890123456789.12345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890f;
        // double => Tamanho: 64 bits | Valores: -4,94E-307 a 1,79E+308 | Valor padrão: 0.0
        double pontoFlutuanteDeTamanhoDobrado = 123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789.12345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890d;

        // nesse exemplo não cheguei ao limite das casas decimais....
        System.out.println(pontoFlutuanteNormal);
        System.out.println(pontoFlutuanteDeTamanhoDobrado);

        // Caracter Unicode
        char caracter = '\u1234'; // Tamanho: 16 bits | Valores: \u0000' a '\uFFFF' | Valor padrão: '\u0000'

        System.out.println(caracter);

        // valor verdade
        // Tamanho: 1 bit | Valores: true ou false | Valor padrão: false
        boolean verdadeiro = true;
        boolean falso = false;
        System.out.println(verdadeiro);
        System.out.println(falso);

        // 1 bit pode receber 2 valores possíveis (0 ou 1)
        // 8 bits são 256 possibilidades (2*2*2*2*2*2*2*2 = 256 ou 2⁸ = 256)
    }
}
