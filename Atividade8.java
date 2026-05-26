import java.util.Scanner; 

public class Atividade8 {
    public static void main(String [] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Identificador de menor valor informado dentre 3 valores ---");
        System.out.println();

        System.out.println("Insira o primeiro valor: ");
        int n1 = leitor.nextInt();

        System.out.println("Insira o segundo valor: ");
        int n2 = leitor.nextInt();

        System.out.println("Insira o terceiro valor: ");
        int n3 = leitor.nextInt();

        if (n1 < n2 && n1 < n3) {
            System.out.println("O menor valor é: " + n1);
        }
        if (n2 < n1 && n2 < n3) {
            System.out.println("O menor valor é: " + n2);
        }
        if (n3 < n1 && n3 < n2) {
            System.out.println("O menor valor é: " + n3);
        }

        leitor.close();
    }
}

