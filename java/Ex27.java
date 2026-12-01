/*
 * O programa sorteia de 1 a 100; o usuário chuta até acertar, com dicas
 * "maior"/"menor" e a contagem de tentativas.
 */

import java.util.*;

public class Ex27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secreto = new Random().nextInt(100) + 1;
        int tentativas = 0;
        while (true) {
            System.out.print("Seu chute (1 a 100): ");
            int chute = Integer.parseInt(sc.nextLine().trim());
            tentativas++;
            if (chute < secreto) {
                System.out.println("É maior!");
            } else if (chute > secreto) {
                System.out.println("É menor!");
            } else {
                System.out.println("Acertou em " + tentativas + " tentativas!");
                break;
            }
        }
    }
}
