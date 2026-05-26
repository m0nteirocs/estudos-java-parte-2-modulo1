import java.util.Scanner;

public class Atividade10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Cálculo de média ponderada e conceito ---");
        System.out.println();

        System.out.println("Insira a nota do trabalho de laboratório: ");
        double notaLaboratorio = leitor.nextDouble();
        System.out.println("Insira a nota da avaliação semestral: ");
        double notaSemestral = leitor.nextDouble();
        System.out.println("Insira a nota do exame final: ");
        double notaExameFinal = leitor.nextDouble();

        double mediaPonderada = ((notaLaboratorio * 2) + (notaSemestral * 3) + (notaExameFinal * 5)) / 10;

        char conceito;
        if (mediaPonderada >= 8.0 && mediaPonderada <= 10.0) {
            conceito = 'A';
        } else if (mediaPonderada >= 7.0 && mediaPonderada < 8.0) {
            conceito = 'B';
        } else if (mediaPonderada >= 6.0 && mediaPonderada < 7.0) {
            conceito = 'C';
        } else if (mediaPonderada >= 5.0 && mediaPonderada < 6.0) {
            conceito = 'D';
        } else {
            conceito = 'E'; 
        }

        System.out.println();
        System.out.println("A média ponderada é: " + mediaPonderada);
        System.out.println("O conceito é: " + conceito);

        leitor.close();
    }
}