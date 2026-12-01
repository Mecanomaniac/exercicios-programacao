/*
 * Leia uma quantidade de segundos e mostre em horas:minutos:segundos.
 */

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Segundos: ");
        int total = Integer.parseInt(sc.nextLine().trim());
        int horas = total / 3600;
        int minutos = total % 3600 / 60;
        int segundos = total % 60;
        System.out.printf("%02d:%02d:%02d%n", horas, minutos, segundos);
    }
}
