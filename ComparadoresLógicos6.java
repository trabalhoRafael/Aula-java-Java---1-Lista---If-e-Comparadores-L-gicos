package exercicio;

import java.util.Scanner;

public class ComparadoresLógicos6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int idade;

        System.out.print("Digite sua idade: ");
        idade = leitor.nextInt();

        if (idade>0 &&idade <= 12) {
            System.out.println("Usuário infantil");
        } else if (idade >= 13 && idade <= 17) {
            System.out.println("Usuário adolescente");
        } else if (idade >= 18 && idade <= 64) {
            System.out.println("Usuário adulto");
        } else if (idade>64){
            System.out.println("Usuário idoso");
        }
        else {
            System.out.println("valor invalido.");
        }

        leitor.close();
    }
}

