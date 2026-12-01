/*
 * Ordene uma lista de números **sem** usar sort (implemente o Bubble Sort).
 */

import java.util.*;

public class Ex38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Números separados por espaço: ");
        String[] partes = sc.nextLine().trim().split("\\s+");
        int[] numeros = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            numeros[i] = Integer.parseInt(partes[i]);
        }
        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }
        System.out.println("Ordenados: " + Arrays.toString(numeros));
    }
}
