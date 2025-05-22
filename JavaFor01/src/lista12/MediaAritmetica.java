package lista12;

 import java.util.Scanner;

public class MediaAritmetica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soma = 0, contador = 0;

        while (true) {
System.out.print("Digite um número (negativo para encerrar): ");
            int numero = scanner.nextInt();
            if (numero < 0) {
                break;
            }
            soma += numero;
            contador++;
        }

        if (contador > 0) {
            double media = (double) soma / contador;
            System.out.println("Média aritmética: " + media);
        } else {
            System.out.println("Nenhum número válido foi inserido.");
        }

        scanner.close();
    }
}