/*
 * Leia uma frase e mostre quantas palavras ela tem.
 */

import java.util.Scanner;

public class Ex32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine().trim();
        int quantidade = frase.isEmpty() ? 0 : frase.split("\\s+").length;
        System.out.println("Palavras: " + quantidade);
    }
}
