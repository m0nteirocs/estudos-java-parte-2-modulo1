import java.util.Scanner; 

public class Atividade9 {
    public static void main(String [] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Programa para fazer o cálculo do salário de um funcionário após o aumento de 30% ---");
        System.out.println();

        System.out.println("Insira o salário do funcionário: ");
        double Salario = leitor.nextDouble();

        double Aumento = Salario * 0.30;

        System.out.println("O salário após o aumento de 30% é: " + (Salario + Aumento));

        leitor.close();
    }    
}
