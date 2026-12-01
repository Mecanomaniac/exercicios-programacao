/*
 * Leia dois números e um operador (+ - * /) e mostre o resultado. Trate a
 * divisão por zero.
 */

import java.util.Scanner;

public class Ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primeiro número: ");
        double a = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Operador (+ - * /): ");
        String op = sc.nextLine().trim();
        System.out.print("Segundo número: ");
        double b = Double.parseDouble(sc.nextLine().trim());
        switch (op) {
            case "+" -> System.out.println("Resultado: " + (a + b));
            case "-" -> System.out.println("Resultado: " + (a - b));
            case "*" -> System.out.println("Resultado: " + (a * b));
            case "/" -> {
                if (b == 0) {
                    System.out.println("Erro: divisão por zero");
                } else {
                    System.out.println("Resultado: " + (a / b));
                }
            }
            default -> System.out.println("Operador inválido");
        }
    }
}
