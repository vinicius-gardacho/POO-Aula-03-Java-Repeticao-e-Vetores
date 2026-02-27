import java.util.Scanner;

public class Exer_2 {
    public static void main(String[] args) {
        double[] notas = new double[3];
        double soma = 0;
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota do aluno " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
            soma += notas[i];
        }
        double media = soma / notas.length;
        System.out.println("A média da turma é: " + media);
        scanner.close();
    }
}