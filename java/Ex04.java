/*
 * Leia três notas e mostre a média com duas casas decimais.
 */

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nota 1: ");
        double n1 = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Nota 2: ");
        double n2 = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Nota 3: ");
        double n3 = Double.parseDouble(sc.nextLine().trim());
        double media = (n1 + n2 + n3) / 3;
        System.out.printf("Média: %.2f%n", media);
    }
}
