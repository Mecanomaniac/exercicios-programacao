/*
 * Leia o preço de um produto e o valor pago; mostre o troco.
 */

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Preço do produto: ");
        double preco = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Valor pago: ");
        double pago = Double.parseDouble(sc.nextLine().trim());
        if (pago < preco) {
            System.out.printf("Faltam R$ %.2f%n", preco - pago);
        } else {
            System.out.printf("Troco: R$ %.2f%n", pago - preco);
        }
    }
}
