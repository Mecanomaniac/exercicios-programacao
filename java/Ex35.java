/*
 * Leia duas palavras e diga se são anagramas ("amor" e "roma").
 */

import java.util.*;

public class Ex35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primeira palavra: ");
        char[] a = sc.nextLine().toLowerCase().replace(" ", "").toCharArray();
        System.out.print("Segunda palavra: ");
        char[] b = sc.nextLine().toLowerCase().replace(" ", "").toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if (Arrays.equals(a, b)) {
            System.out.println("São anagramas");
        } else {
            System.out.println("Não são anagramas");
        }
    }
}
