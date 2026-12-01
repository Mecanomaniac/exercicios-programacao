/*
 * Leia um ano e diga se é bissexto (divisível por 4 e não por 100, ou
 * divisível por 400).
 */

import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ano: ");
        int ano = Integer.parseInt(sc.nextLine().trim());
        if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0) {
            System.out.println(ano + " é bissexto");
        } else {
            System.out.println(ano + " não é bissexto");
        }
    }
}
