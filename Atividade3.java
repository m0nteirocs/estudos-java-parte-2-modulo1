import java.util.Scanner;

public class Atividade3 {
    public static void main(String [] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Cálculo de Raízes de Uma Equação ---");

        System.out.println();

        System.out.println("Insira o valor A: ");
        double A = leitor.nextDouble();

        System.out.println("Insira o valor B: ");
        double B = leitor.nextDouble();

        System.out.println("Insira o valor C: ");
        double C = leitor.nextDouble();

        double Delta = (B * B) - (4 * A * C);

        System.out.println("O valor de Delta é: " + Delta);

        if (Delta < 0) {
            System.out.println("Não existem valores reais. ");
        }

        else if (Delta > 0) {
            System.out.println("Existem duas raizes reais. ");
        }        

        else {
            System.out.println("Existe uma raiz real. ");
        }
        leitor.close();
    }
}