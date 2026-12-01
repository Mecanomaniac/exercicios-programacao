/*
 * Leia números até o usuário digitar 0; mostre a soma, a quantidade e a média.
 */

import java.util.Scanner;

public class Ex28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double soma = 0;
        int quantidade = 0;
        while (true) {
            System.out.print("Número (0 para parar): ");
            double n = Double.parseDouble(sc.nextLine().trim());
            if (n == 0) {
                break;
            }
            soma += n;
            quantidade++;
        }
        System.out.println("Soma: " + soma);
        System.out.println("Quantidade: " + quantidade);
        if (quantidade > 0) {
            System.out.printf("Média: %.2f%n", soma / quantidade);
        }
    }
}
