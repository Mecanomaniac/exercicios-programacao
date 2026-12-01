/*
 * Leia uma frase e mostre quantas vezes cada letra aparece (use dict em Python
 * e HashMap em Java).
 */

import java.util.*;

public class Ex42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine();
        Map<Character, Integer> frequencia = new TreeMap<>();
        for (char c : frase.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                frequencia.put(c, frequencia.getOrDefault(c, 0) + 1);
            }
        }
        for (Map.Entry<Character, Integer> item : frequencia.entrySet()) {
            System.out.println(item.getKey() + ": " + item.getValue());
        }
    }
}
