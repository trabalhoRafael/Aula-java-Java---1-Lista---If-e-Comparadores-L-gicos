package exercicio;

import java.util.Scanner;
public class ComparadoresLógicos13 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int ano;

        System.out.println("Verificador de ano bissexto");
        System.out.print("Digite um ano: ");
        ano = leitor.nextInt();

        // Regra: (divisível por 4 E não por 100) OU (divisível por 400)
        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println("O ano é bissexto");
        } else {
            System.out.println("O ano não é bissexto");
        }

        leitor.close();
    }
}

