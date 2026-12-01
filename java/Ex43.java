/*
 * Crie funções celsiusParaFahrenheit, kmParaMilhas e reaisParaDolares e um
 * menu para escolher qual usar.
 */

import java.util.Scanner;

public class Ex43 {
    static final double COTACAO_DOLAR = 5.30;

    static double celsiusParaFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    static double kmParaMilhas(double km) {
        return km / 1.609;
    }

    static double reaisParaDolares(double reais) {
        return reais / COTACAO_DOLAR;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - Celsius para Fahrenheit");
        System.out.println("2 - Km para milhas");
        System.out.println("3 - Reais para dólares");
        System.out.print("Opção: ");
        String opcao = sc.nextLine().trim();
        System.out.print("Valor: ");
        double valor = Double.parseDouble(sc.nextLine().trim());
        switch (opcao) {
            case "1" -> System.out.printf("%.2f °F%n", celsiusParaFahrenheit(valor));
            case "2" -> System.out.printf("%.2f milhas%n", kmParaMilhas(valor));
            case "3" -> System.out.printf("US$ %.2f%n", reaisParaDolares(valor));
            default -> System.out.println("Opção inválida");
        }
    }
}
