import java.util.Scanner;

public class Atividade4 {
    public static void main(String [] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Pode ou não ser um triângulo ---");

        System.out.println();

        System.out.println("Insira o valor A: ");
        int A = leitor.nextInt();

        System.out.println("Insira o valor B: ");
        int B = leitor.nextInt();

        System.out.println("Insira o valor C: ");
        int C = leitor.nextInt();

        if ((A + B > C) && (A + C > B) && (B + C > A)) {
            System.out.println("Os lados formam um triângulo. ");
        }

        else {
            System.out.println("Os valores informados não podem formar um triângulo. ");
        }
        leitor.close();
    }
}