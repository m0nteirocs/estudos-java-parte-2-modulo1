import java.util.Scanner;

public class Atividade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro valor inteiro: ");
        int valor1 = scanner.nextInt();

        System.out.print("Digite o segundo valor inteiro: ");
        int valor2 = scanner.nextInt();

        int diferenca;

        if (valor1 > valor2) {
            diferenca = valor1 - valor2;
        } else if (valor2 > valor1) {
            diferenca = valor2 - valor1;
        } else {
            
            diferenca = 0;
        }

        System.out.println("A diferença do maior pelo menor é: " + diferenca);

        scanner.close();
    }
}