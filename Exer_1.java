import java.util.Scanner;

public class Exer_1 {
    public static void main(String[] args) {
        int[] numeros = new int[5];
        int soma = 0;
        int maior = Integer.MIN_VALUE;
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite um número inteiro: ");
            numeros[i] = scanner.nextInt();
            soma += numeros[i];
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }

        System.out.println("A soma total dos números é: " + soma);
        System.out.println("O maior número digitado é: " + maior);
        scanner.close();
    }
}