/*
 * Leia N e mostre N! usando laço.
 */

import java.util.Scanner;

public class Ex23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        long fatorial = 1;
        for (int i = 2; i <= n; i++) {
            fatorial *= i;
        }
        System.out.println(n + "! = " + fatorial);
    }
}
