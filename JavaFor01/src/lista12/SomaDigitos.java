package lista12;

import java.util.Scanner;

public class SomaDigitos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        int soma = 0;

        for (int n = Math.abs(numero); n > 0; n /= 10) {
            soma += n % 10;
        }

        System.out.println("Soma dos dígitos: " + soma);
        scanner.close();
    }
}