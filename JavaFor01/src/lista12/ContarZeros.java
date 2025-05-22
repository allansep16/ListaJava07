package lista12;

import java.util.Scanner;

public class ContarZeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        String numero = scanner.next();
        int contZero = 0;

        for (int i = 0; i < numero.length(); i++) {
            if (numero.charAt(i) == '0') {
                contZero++;
            }
        }

        System.out.println("Quantidade de dígitos zero: " + contZero);
        scanner.close();
    }
}