/*
 * Leia três lados: diga se formam triângulo e se é equilátero, isósceles ou
 * escaleno.
 */

import java.util.Scanner;

public class Ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Lado A: ");
        double a = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Lado B: ");
        double b = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Lado C: ");
        double c = Double.parseDouble(sc.nextLine().trim());
        if (a < b + c && b < a + c && c < a + b) {
            if (a == b && b == c) {
                System.out.println("Triângulo equilátero");
            } else if (a == b || a == c || b == c) {
                System.out.println("Triângulo isósceles");
            } else {
                System.out.println("Triângulo escaleno");
            }
        } else {
            System.out.println("Esses lados não formam um triângulo");
        }
    }
}
