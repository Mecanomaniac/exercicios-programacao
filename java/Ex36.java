/*
 * Leia 10 números para uma lista e mostre o maior, o menor e a média.
 */

import java.util.Scanner;

public class Ex36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[10];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = Double.parseDouble(sc.nextLine().trim());
        }
        double maior = numeros[0], menor = numeros[0], soma = 0;
        for (double n : numeros) {
            if (n > maior) {
                maior = n;
            }
            if (n < menor) {
                menor = n;
            }
            soma += n;
        }
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
        System.out.printf("Média: %.2f%n", soma / numeros.length);
    }
}
