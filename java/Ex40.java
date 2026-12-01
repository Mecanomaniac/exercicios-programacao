/*
 * Leia números e mostre a lista sem repetidos, mantendo a ordem.
 */

import java.util.*;

public class Ex40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Números separados por espaço: ");
        String[] partes = sc.nextLine().trim().split("\\s+");
        List<Integer> semRepetidos = new ArrayList<>();
        for (String parte : partes) {
            int n = Integer.parseInt(parte);
            if (!semRepetidos.contains(n)) {
                semRepetidos.add(n);
            }
        }
        System.out.println("Sem repetidos: " + semRepetidos);
    }
}
