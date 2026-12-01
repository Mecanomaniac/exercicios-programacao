/*
 * Leia dois números e mostre o maior (ou diga que são iguais).
 */

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primeiro número: ");
        double a = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Segundo número: ");
        double b = Double.parseDouble(sc.nextLine().trim());
        if (a > b) {
            System.out.println("Maior: " + a);
        } else if (b > a) {
            System.out.println("Maior: " + b);
        } else {
            System.out.println("Os números são iguais");
        }
    }
}
