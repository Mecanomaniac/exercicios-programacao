/*
 * Crie a classe ContaBancaria com titular e saldo e métodos depositar, sacar
 * (sem deixar o saldo negativo) e extrato.
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Titular: ");
        ContaBancaria conta = new ContaBancaria(sc.nextLine());
        conta.depositar(500);
        conta.sacar(200);
        conta.sacar(1000);
        conta.extrato();
    }
}

class ContaBancaria {
    private final String titular;
    private double saldo = 0;
    private final List<String> historico = new ArrayList<>();

    ContaBancaria(String titular) {
        this.titular = titular;
    }

    void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido");
            return;
        }
        saldo += valor;
        historico.add(String.format("Depósito: +R$ %.2f", valor));
    }

    void sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            System.out.printf("Saque de R$ %.2f negado: saldo insuficiente%n", valor);
            return;
        }
        saldo -= valor;
        historico.add(String.format("Saque:    -R$ %.2f", valor));
    }

    void extrato() {
        System.out.println("Extrato de " + titular);
        for (String linha : historico) {
            System.out.println(linha);
        }
        System.out.printf("Saldo:     R$ %.2f%n", saldo);
    }
}
