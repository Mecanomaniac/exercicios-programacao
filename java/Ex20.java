/*
 * Leia N e conte de N até 0, depois mostre Fogo!.
 */

import java.util.Scanner;

public class Ex20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = n; i >= 0; i--) {
            System.out.println(i);
        }
        System.out.println("Fogo!");
    }
}
