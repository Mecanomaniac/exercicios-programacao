/*
 * Leia um preço e mostre o valor com 15% de desconto.
 */

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Preço: ");
        double preco = Double.parseDouble(sc.nextLine().trim());
        System.out.printf("Com 15%% de desconto: R$ %.2f%n", preco * 0.85);
    }
}
