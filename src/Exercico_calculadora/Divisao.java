package Exercico_calculadora;

public class Divisao {

    public static double dividir (double a, double b) {
        if (b == 0) {
            System.out.println("Não pode dividir por zero");
            return 0;
        }
        return a / b;
    }
}
