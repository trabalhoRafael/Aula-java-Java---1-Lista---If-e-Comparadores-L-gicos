package exercicio;

import java.util.Scanner;

public class ComparadoresLógicos8 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n1;

        System.out.print("Digite um número: ");
        n1 = leitor.nextInt();

        if (n1 > 0) {
            System.out.println("Número positivo");
        } else if (n1 == 0) {
            System.out.println("Número neutro");
        } else {
            System.out.println("Número negativo");
        }

        leitor.close();
    }
}

