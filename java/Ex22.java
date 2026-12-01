/*
 * Leia N e mostre a soma de 1 até N.
 */

import java.util.Scanner;

public class Ex22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        long soma = 0;
        for (int i = 1; i <= n; i++) {
            soma += i;
        }
        System.out.println("Soma: " + soma);
    }
}
