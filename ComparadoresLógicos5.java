package exercicio;

import java.util.Scanner;

public class ComparadoresLógicos5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int idade;

        System.out.print("Digite sua idade: ");
        idade = leitor.nextInt(); // Usamos nextInt() para ler números inteiros

        if (idade >= 16) {
            System.out.println("Usuário pode votar");
        } else if (idade>0 && idade<16){
            System.out.println("Usuário nao pode votar");
        }
        else {
            System.out.println("valor invalido!");
        }

        leitor.close();
    }
}

