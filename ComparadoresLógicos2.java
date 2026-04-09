package exercicio;
import java.util.Scanner;
public class ComparadoresLógicos2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double produto, desconto, valorFinal;

        System.out.print("Preço do produto: R$ ");
        produto = leitor.nextDouble();

        // Cálculo do desconto de 10%
        desconto = produto * 10 / 100;
        valorFinal = produto - desconto;

        if (produto <= 100) {
            System.out.println("Valor do produto: R$ " + produto);
            System.out.println("Valor do desconto: R$ " + desconto);
            System.out.println("Valor com desconto: R$ " + valorFinal);
        } else {
            valorFinal = produto;
            System.out.println("Valor do produto: R$ " + produto);
            System.out.println("Valor do desconto: Desconto não aplicável");
            System.out.println("Valor final: R$ " + valorFinal);
        }

        leitor.close();
    }
}

