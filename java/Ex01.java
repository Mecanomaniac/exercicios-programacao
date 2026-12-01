/*
 * Leia o nome da pessoa e mostre Olá, <nome>!.
 */

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.println("Olá, " + nome + "!");
    }
}
