/*
 * Leia dois números e mostre soma, subtração, multiplicação e divisão.
 */

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primeiro número: ");
        double a = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Segundo número: ");
        double b = Double.parseDouble(sc.nextLine().trim());
        System.out.println("Soma: " + (a + b));
        System.out.println("Subtração: " + (a - b));
        System.out.println("Multiplicação: " + (a * b));
        if (b != 0) {
            System.out.println("Divisão: " + (a / b));
        } else {
            System.out.println("Divisão: impossível dividir por zero");
        }
    }
}
