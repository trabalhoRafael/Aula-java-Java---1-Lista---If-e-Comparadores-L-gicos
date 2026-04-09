package exercicio;

import java.util.Scanner;

public class ComparadoresLógicos4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int idade;

        System.out.print("Digite sua idade: ");
        idade = leitor.nextInt(); // Usamos nextInt() para ler números inteiros

        if (idade >= 18) {
            System.out.println("Usuário maior de idade");
        } else if (idade>0 && idade<18){
            System.out.println("Usuário menor de idade");
        }
        else {
            System.out.println("valor invalido!");
        }

        leitor.close();
    }
}

