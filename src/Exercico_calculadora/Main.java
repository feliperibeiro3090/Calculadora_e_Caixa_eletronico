package Exercico_calculadora;

import java.util.Scanner;

class Calculadora {
    public static void main(String[] args) {

        int num = -1;
        Scanner teclado = new Scanner(System.in);

        while (num != 0) {

            System.out.println("\n1 - Exercico_calculadora.Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("0 - Sair");
            System.out.print("Escolha um número: ");

            num = teclado.nextInt();

            if (num >= 1 && num <= 4) {

                System.out.print("Digite o primeiro número: ");
                int a = teclado.nextInt();

                System.out.print("Digite o segundo número: ");
                int b = teclado.nextInt();

                if (num == 1) {
                    System.out.println("Resultado: " + Soma.somar(a, b));
                } else if (num == 2) {
                    System.out.println("Resultado: " + Subtracao.subtrair(a, b));
                } else if (num == 3) {
                    System.out.println("Resultado: " + Multiplicacao.multiplicar(a, b));
                } else if (num == 4) {
                    System.out.println("Resultado: " + Divisao.dividir(a, b));
                }

            } else if (num != 0) {
                System.out.println("Opção inválida!");
            }
        }

        System.out.println("Programa encerrado.");
    }
}