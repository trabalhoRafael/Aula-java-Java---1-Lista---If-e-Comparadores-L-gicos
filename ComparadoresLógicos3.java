package exercicio;
import java.util.Scanner;
public class ComparadoresLógicos3 {
    public static void main(String[] args) {


        Scanner leitor = new Scanner(System.in);
        double temperatura;

        System.out.print("Digite a temperatura em ºC: ");
        temperatura = leitor.nextDouble();

         if (temperatura>0&&temperatura <= 40) {
             System.out.println("Temperatura dentro dos limites normais");
         }
         else if (temperatura>40){
             System.out.println("Temperatura extremamente alta");
         }
         else {
             System.out.println("valor invalido");
         }

         leitor.close();



    }
}

