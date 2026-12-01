/*
 * Leia um inteiro e mostre o anterior e o próximo.
 */

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        System.out.println("Antecessor: " + (n - 1));
        System.out.println("Sucessor: " + (n + 1));
    }
}
