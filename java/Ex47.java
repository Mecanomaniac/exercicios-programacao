/*
 * Crie a classe Retangulo com largura e altura e métodos area() e perimetro().
 */

import java.util.Scanner;

public class Ex47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Largura: ");
        double largura = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Altura: ");
        double altura = Double.parseDouble(sc.nextLine().trim());
        Retangulo r = new Retangulo(largura, altura);
        System.out.println("Área: " + r.area());
        System.out.println("Perímetro: " + r.perimetro());
    }
}

class Retangulo {
    private final double largura;
    private final double altura;

    Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    double area() {
        return largura * altura;
    }

    double perimetro() {
        return 2 * (largura + altura);
    }
}
