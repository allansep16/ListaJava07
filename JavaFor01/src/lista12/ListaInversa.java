package lista12;

 import java.util.Scanner;

public class ListaInversa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 System.out.print("Quantos elementos deseja inserir? ");
        int n = scanner.nextInt();
        int[] lista = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            lista[i] = scanner.nextInt();
        }

        System.out.println("Lista em ordem inversa:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(lista[i] + " ");
        }

        scanner.close();
    }
}