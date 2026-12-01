/*
 * Mostre os N primeiros termos da sequência de Fibonacci.
 */

import java.util.Scanner;

public class Ex26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos termos: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        long a = 0, b = 1;
        StringBuilder termos = new StringBuilder();
        for (int i = 0; i < n; i++) {
            termos.append(a).append(" ");
            long proximo = a + b;
            a = b;
            b = proximo;
        }
        System.out.println(termos.toString().trim());
    }
}
