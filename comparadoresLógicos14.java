package exercicio;

import java.util.Scanner;

public class comparadoresLógicos14 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double nota;

        System.out.print("Digite a nota do aluno: ");
        nota = leitor.nextDouble();

        if (nota>0&& nota < 7) {
            System.out.println("Aluno reprovado");
        } else if (nota>0&& nota>7){
            System.out.println("Aluno aprovado");
        }
        else {
            System.out.println("valor invalido");
        }

        leitor.close();
    }
}

