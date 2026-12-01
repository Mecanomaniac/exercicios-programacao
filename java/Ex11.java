/*
 * Leia um número e diga se é par ou ímpar.
 */

import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        if (n % 2 == 0) {
            System.out.println(n + " é par");
        } else {
            System.out.println(n + " é ímpar");
        }
    }
}
