/*
 * Leia uma palavra e mostre-a ao contrário.
 */

import java.util.Scanner;

public class Ex29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Palavra: ");
        String palavra = sc.nextLine();
        System.out.println(new StringBuilder(palavra).reverse());
    }
}
