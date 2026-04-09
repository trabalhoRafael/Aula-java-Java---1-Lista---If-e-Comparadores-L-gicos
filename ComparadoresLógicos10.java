package exercicio;

import java.util.Scanner;

public class ComparadoresLógicos10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n1, n2;

        System.out.print("Digite um número: ");
        n1 = leitor.nextInt();

        System.out.print("Digite outro número: ");
        n2 = leitor.nextInt();

        if (n1 == n2) {
            System.out.println("Os valores são iguais");
        } else {
            System.out.println("Os valores não são iguais");
        }

        leitor.close();
    }
}

