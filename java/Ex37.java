/*
 * Leia 10 números e separe-os em duas listas: pares e ímpares.
 */

import java.util.*;

public class Ex37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> pares = new ArrayList<>();
        List<Integer> impares = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int n = Integer.parseInt(sc.nextLine().trim());
            if (n % 2 == 0) {
                pares.add(n);
            } else {
                impares.add(n);
            }
        }
        System.out.println("Pares: " + pares);
        System.out.println("Ímpares: " + impares);
    }
}
