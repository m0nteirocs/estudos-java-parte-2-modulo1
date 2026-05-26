import java.util.Scanner;

public class Atividade2 {
    public static void main(String [] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Faixa Permitida de Valor ---");

        System.out.println();

        System.out.println("Insira o valor: ");
        double Valor = leitor.nextDouble();

if (Valor >= 1 && Valor <= 9) {
    System.out.println("O valor está na faixa permitida");
    } else {
        System.out.println("O valor está fora da faixa permitida");
    }
        leitor.close();
    }
}