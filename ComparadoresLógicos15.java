package exercicio;

import java.util.Scanner;
public class ComparadoresLógicos15 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double a, b, c;

        System.out.print("Escreva o valor de a: ");
        a = leitor.nextDouble();
        System.out.print("Escreva o valor de b: ");
        b = leitor.nextDouble();
        System.out.print("Escreva o valor de c: ");
        c = leitor.nextDouble();

        // Condição: a soma de dois lados deve ser sempre maior que o terceiro
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Os valores podem formar um triângulo");
        } else {
            System.out.println("Os valores não podem formar um triângulo");
        }

        leitor.close();
    }
}


