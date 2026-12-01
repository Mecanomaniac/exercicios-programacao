/*
 * Calcule o máximo divisor comum de dois números com o algoritmo de Euclides
 * (recursivo).
 */

import java.util.Scanner;

public class Ex45 {
    static int mdc(int a, int b) {
        if (b == 0) {
            return a;
        }
        return mdc(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primeiro número: ");
        int a = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Segundo número: ");
        int b = Integer.parseInt(sc.nextLine().trim());
        System.out.println("MDC: " + mdc(a, b));
    }
}
