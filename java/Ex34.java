/*
 * Leia um texto e um deslocamento e codifique cada letra (A + 3 = D). Faça
 * também a decodificação.
 */

import java.util.Scanner;

public class Ex34 {
    static String cifrar(String texto, int deslocamento) {
        StringBuilder resultado = new StringBuilder();
        for (char c : texto.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                resultado.append((char) (((c - 'a' + deslocamento) % 26 + 26) % 26 + 'a'));
            } else if (c >= 'A' && c <= 'Z') {
                resultado.append((char) (((c - 'A' + deslocamento) % 26 + 26) % 26 + 'A'));
            } else {
                resultado.append(c);
            }
        }
        return resultado.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Texto: ");
        String texto = sc.nextLine();
        System.out.print("Deslocamento: ");
        int deslocamento = Integer.parseInt(sc.nextLine().trim());
        String codificado = cifrar(texto, deslocamento);
        System.out.println("Codificado: " + codificado);
        System.out.println("Decodificado: " + cifrar(codificado, -deslocamento));
    }
}
