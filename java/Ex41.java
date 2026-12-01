/*
 * Leia uma matriz 3×3 e mostre a soma da diagonal principal e a matriz
 * transposta.
 */

import java.util.Scanner;

public class Ex41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Posição [" + i + "][" + j + "]: ");
                matriz[i][j] = Integer.parseInt(sc.nextLine().trim());
            }
        }

        int diagonal = 0;
        for (int i = 0; i < 3; i++) {
            diagonal += matriz[i][i];
        }
        System.out.println("Soma da diagonal principal: " + diagonal);

        System.out.println("Transposta:");
        for (int j = 0; j < 3; j++) {
            System.out.println(matriz[0][j] + " " + matriz[1][j] + " " + matriz[2][j]);
        }
    }
}
