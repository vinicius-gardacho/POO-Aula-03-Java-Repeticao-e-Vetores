import java.util.Scanner;

public class Exer_4 {
    public static void main(String[] args) {
        int[] vetor = {10, 20, 30, 40, 50, 60 ,70, 80, 90, 100};
        int numeroDigitado;
        boolean encontrado = false;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        numeroDigitado = scanner.nextInt();

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == numeroDigitado) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("Encontrado");
        } else {
            System.out.println("Não encontrado");
        }

        scanner.close();
    }
}