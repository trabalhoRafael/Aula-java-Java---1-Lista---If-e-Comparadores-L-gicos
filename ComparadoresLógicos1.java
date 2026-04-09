import java.util.Scanner;

public class ComparadoresLógicos1 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double salario;

        System.out.print("Salário do usuário: R$ ");
        salario = leitor.nextDouble();

        if (salario >= 2000.00) {
            System.out.println("Salário alto");
        } else if (salario>0 && salario<=2000){
            System.out.println("Salário baixo");
        }
        else {
            System.out.println("valor invalido");
        }

        leitor.close();
    }
}

