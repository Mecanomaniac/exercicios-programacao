/*
 * Leia o raio e mostre a área (π × r²).
 */

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Raio: ");
        double r = Double.parseDouble(sc.nextLine().trim());
        double area = Math.PI * r * r;
        System.out.printf("Área: %.2f%n", area);
    }
}
