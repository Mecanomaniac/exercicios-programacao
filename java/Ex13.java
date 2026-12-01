/*
 * Leia três números e mostre o maior, sem usar max.
 */

import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primeiro número: ");
        double a = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Segundo número: ");
        double b = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Terceiro número: ");
        double c = Double.parseDouble(sc.nextLine().trim());
        double maior = a;
        if (b > maior) {
            maior = b;
        }
        if (c > maior) {
            maior = c;
        }
        System.out.println("Maior: " + maior);
    }
}
