package exercicio;

import java.util.Scanner;

public class ComparadoresLógicos7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n1, n2, n3;

        System.out.println("Comparador de 3 números:");

        System.out.print("Digite o valor 1: ");
        n1 = leitor.nextInt();

        System.out.print("Digite o valor 2: ");
        n2 = leitor.nextInt();

        System.out.print("Digite o valor 3: ");
        n3 = leitor.nextInt();

        if (n1 > n2 && n1 > n3) {
            System.out.println("Número maior: " + n1);
        } else if (n2 > n1 && n2 > n3) {
            System.out.println("Número maior: " + n2);
        } else {
            System.out.println("Número maior: " + n3);
        }

        leitor.close();
    }
}

