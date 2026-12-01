/*
 * Diga se uma frase é palíndromo, ignorando espaços e maiúsculas ("Socorram me
 * subi no onibus em Marrocos").
 */

import java.util.Scanner;

public class Ex30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine();
        String limpa = frase.toLowerCase().replaceAll("[^\\p{L}\\p{N}]", "");
        String invertida = new StringBuilder(limpa).reverse().toString();
        if (limpa.equals(invertida)) {
            System.out.println("É palíndromo");
        } else {
            System.out.println("Não é palíndromo");
        }
    }
}
