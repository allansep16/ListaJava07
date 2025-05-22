package lista12;

import java.util.Scanner;

public class SomaDigitosPares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o início do intervalo: ");
        int inicio = scanner.nextInt();
        System.out.print("Digite o fim do intervalo: ");
        int fim = scanner.nextInt();
        int somaTotal = 0;

        for (int i = inicio; i <= fim; i++) {
            if (i % 2 == 0) {
                int num = i;
                while (num > 0) {
                    somaTotal += num % 10;
                    num /= 10;
                }
            }
        }

        System.out.println("Soma dos dígitos dos números pares no intervalo: " + somaTotal);
        scanner.close();
    }
}