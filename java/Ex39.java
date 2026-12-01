/*
 * Dada uma lista de nomes, leia um nome e diga em que posição ele está (ou que
 * não existe).
 */

import java.util.Scanner;

public class Ex39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = {"Ana", "Bruno", "Carla", "Diego", "Eduarda"};
        System.out.print("Nome: ");
        String busca = sc.nextLine();
        int posicao = -1;
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].equalsIgnoreCase(busca)) {
                posicao = i;
                break;
            }
        }
        if (posicao >= 0) {
            System.out.println(nomes[posicao] + " está na posição " + posicao);
        } else {
            System.out.println(busca + " não está na lista");
        }
    }
}
