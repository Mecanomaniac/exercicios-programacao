/*
 * Calcule N! com uma função recursiva.
 */

import java.util.Scanner;

public class Ex44 {
    static long fatorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * fatorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        System.out.println(n + "! = " + fatorial(n));
    }
}
