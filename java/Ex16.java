/*
 * Leia peso e altura, calcule o IMC e mostre a faixa (abaixo, normal,
 * sobrepeso, obesidade).
 */

import java.util.Scanner;

public class Ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Peso (kg): ");
        double peso = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Altura (m): ");
        double altura = Double.parseDouble(sc.nextLine().trim());
        double imc = peso / (altura * altura);
        String faixa;
        if (imc < 18.5) {
            faixa = "abaixo do peso";
        } else if (imc < 25) {
            faixa = "peso normal";
        } else if (imc < 30) {
            faixa = "sobrepeso";
        } else {
            faixa = "obesidade";
        }
        System.out.printf("IMC: %.1f (%s)%n", imc, faixa);
    }
}
