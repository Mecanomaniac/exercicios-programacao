/*
 * Crie uma função que recebe um CPF (texto) e diz se ele é válido pelos
 * dígitos verificadores.
 */

import java.util.Scanner;

public class Ex46 {
    static boolean cpfValido(String cpf) {
        String numeros = cpf.replaceAll("\\D", "");
        if (numeros.length() != 11 || numeros.chars().distinct().count() == 1) {
            return false;
        }
        int[] digitos = new int[11];
        for (int i = 0; i < 11; i++) {
            digitos[i] = numeros.charAt(i) - '0';
        }
        for (int tamanho = 9; tamanho <= 10; tamanho++) {
            int soma = 0;
            for (int i = 0; i < tamanho; i++) {
                soma += digitos[i] * (tamanho + 1 - i);
            }
            int verificador = soma * 10 % 11 % 10;
            if (verificador != digitos[tamanho]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        if (cpfValido(cpf)) {
            System.out.println("CPF válido");
        } else {
            System.out.println("CPF inválido");
        }
    }
}
