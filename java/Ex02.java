/*
 * Leia dois números inteiros e mostre a soma.
 */

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primeiro número: ");
        int a = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Segundo número: ");
        int b = Integer.parseInt(sc.nextLine().trim());
        System.out.println("Soma: " + (a + b));
    }
}
