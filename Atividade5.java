import java.util.Scanner;

public class Atividade5 {
    public static void main(String [] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Identificador de números divisíveis por 2 ou 3 ---");

        System.out.println();

        System.out.println("Insira o primeiro número: ");
        int n1 = leitor.nextInt();

        System.out.println("Insira o segundo número: ");
        int n2 = leitor.nextInt();

        System.out.println("Insira o terceiro número: ");
        int n3 = leitor.nextInt();

        System.out.println("Insira o quarto número: ");
        int n4 = leitor.nextInt();

        System.out.println("\nValores divisíveis por 2 e 3: ");

        if (n1 % 2 == 0 && n1 % 3 == 0) {
            System.out.println(n1);
        }

        if (n2 % 2 == 0 && n2 % 3 == 0) {
            System.out.println(n2 );
        }

        if (n3 % 2 == 0 && n3 % 3 == 0) {
            System.out.println(n3);
        }

        if ( n4 % 2 == 0 && n4 % 3 == 0) {
            System.out.println(n4);
        }
        leitor.close();
    }
}