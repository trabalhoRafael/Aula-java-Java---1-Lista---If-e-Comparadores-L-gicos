package exercicio;

import java.util.Scanner;
public class ComparadoresLógicos12 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n1, n2, n3;

        System.out.print("Digite o primeiro número: ");
        n1 = leitor.nextInt();
        System.out.print("Digite o segundo número: ");
        n2 = leitor.nextInt();
        System.out.print("Digite o terceiro número: ");
        n3 = leitor.nextInt();

        // Lógica para encontrar o MAIOR
        if (n1 > n2 && n1 > n3) {
            System.out.println("Maior: " + n1);
        } else if (n2 > n1 && n2 > n3) {
            System.out.println("Maior: " + n2);
        } else {
            System.out.println("Maior: " + n3);
        }

        // Lógica para encontrar o MENOR
        if (n1 <= n2 && n1 <= n3) {
            System.out.println("Menor: " + n1);
        } else if (n2 <= n1 && n2 <= n3) {
            System.out.println("Menor: " + n2);
        } else {
            System.out.println("Menor: " + n3);
        }

        leitor.close();
    }
}

