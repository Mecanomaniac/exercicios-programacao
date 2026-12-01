/*
 * Leia uma temperatura em °C e converta (F = C × 9/5 + 32).
 */

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Temperatura em °C: ");
        double c = Double.parseDouble(sc.nextLine().trim());
        double f = c * 9 / 5 + 32;
        System.out.printf("%.1f °C = %.1f °F%n", c, f);
    }
}
