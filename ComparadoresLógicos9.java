package exercicio;

import java.util.Scanner;

public class ComparadoresLógicos9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int temperatura;

        System.out.print("Temperatura em Celsius: ");
        temperatura = leitor.nextInt();

        if (temperatura <= 14) {
            System.out.println("Está frio");
        } else if (temperatura >= 15 && temperatura <= 25) {
            System.out.println("Temperatura agradável");
        } else {
            System.out.println("Está quente");
        }

        leitor.close();
    }
}

