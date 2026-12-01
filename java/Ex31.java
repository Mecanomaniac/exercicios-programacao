/*
 * Conte quantas vogais há em uma frase.
 */

import java.util.Scanner;

public class Ex31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine();
        String vogais = "aeiouáéíóúâêôãõà";
        int quantidade = 0;
        for (char c : frase.toLowerCase().toCharArray()) {
            if (vogais.indexOf(c) >= 0) {
                quantidade++;
            }
        }
        System.out.println("Vogais: " + quantidade);
    }
}
