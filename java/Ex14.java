/*
 * Leia a média: ≥ 7 aprovado, entre 5 e 6.9 recuperação, < 5 reprovado.
 */

import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Média: ");
        double media = Double.parseDouble(sc.nextLine().trim());
        if (media >= 7) {
            System.out.println("Aprovado");
        } else if (media >= 5) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
        }
    }
}
