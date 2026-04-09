package exercicio;

import java.util.Scanner;

public class ComparadoresLógicos11 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n1;

        System.out.print("Digite um número: ");
        n1 = leitor.nextInt();

        // O operador % pega o resto da divisão por 5
        if (n1 % 5 == 0) {
            System.out.println("Divisível por 5");
        } else {
            System.out.println("Não divisível por 5");
        }

        leitor.close();
    }
}

