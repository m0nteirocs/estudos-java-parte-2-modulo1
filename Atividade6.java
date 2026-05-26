import java.util.Scanner;

public class Atividade6 {
    public static void main(String [] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Identificador de números divisíveis por 2 e 3 ---");

        System.out.println("Insira o número: ");
        int numero = leitor.nextInt();

        if (numero % 2 == 0 && numero % 3 == 0) {
            System.out.println("O número " + numero + " é divisível por 2 e 3.");
        } else {
            System.out.println("O número " + numero + " NÃO é divisível por 2 e 3 ao mesmo tempo.");
        }

        leitor.close();
    }
}