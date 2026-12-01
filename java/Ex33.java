/*
 * Mostre a frase em maiúsculas, em minúsculas e com a primeira letra de cada
 * palavra maiúscula.
 */

import java.util.Scanner;

public class Ex33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine();
        System.out.println(frase.toUpperCase());
        System.out.println(frase.toLowerCase());
        StringBuilder titulo = new StringBuilder();
        boolean inicioPalavra = true;
        for (char c : frase.toCharArray()) {
            if (inicioPalavra) {
                titulo.append(Character.toUpperCase(c));
            } else {
                titulo.append(Character.toLowerCase(c));
            }
            inicioPalavra = !Character.isLetter(c);
        }
        System.out.println(titulo);
    }
}
