/*
 * Mostre todos os números primos de 2 até N.
 */

import java.util.Scanner;

public class Ex25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        StringBuilder primos = new StringBuilder();
        for (int numero = 2; numero <= n; numero++) {
            boolean primo = true;
            for (int i = 2; i * i <= numero; i++) {
                if (numero % i == 0) {
                    primo = false;
                    break;
                }
            }
            if (primo) {
                primos.append(numero).append(" ");
            }
        }
        System.out.println(primos.toString().trim());
    }
}
