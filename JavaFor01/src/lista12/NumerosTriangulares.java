package lista12;

import java.util.Scanner;

public class NumerosTriangulares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Quantos termos da série triangular deseja ver? ");
        int n = scanner.nextInt();

        System.out.println("Série de números triangulares:");
        for (int i = 1; i <= n; i++) {
            int triangular = i * (i + 1) / 2;
            System.out.println("Termo " + i + ": " + triangular);
        }

        scanner.close();
    }
}