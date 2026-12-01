/*
 * Programa com menu (adicionar, listar, buscar, remover, sair) que guarda
 * contatos (nome, telefone, e-mail) usando uma classe Contato e salva tudo em
 * um arquivo de texto para não perder ao fechar.
 */

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex50 {
    static final Path ARQUIVO = Path.of("contatos.txt");

    static List<Contato> carregar() throws IOException {
        List<Contato> contatos = new ArrayList<>();
        if (Files.exists(ARQUIVO)) {
            for (String linha : Files.readAllLines(ARQUIVO, StandardCharsets.UTF_8)) {
                String[] partes = linha.split(";", -1);
                if (partes.length == 3) {
                    contatos.add(new Contato(partes[0], partes[1], partes[2]));
                }
            }
        }
        return contatos;
    }

    static void salvar(List<Contato> contatos) throws IOException {
        List<String> linhas = new ArrayList<>();
        for (Contato c : contatos) {
            linhas.add(c.nome + ";" + c.telefone + ";" + c.email);
        }
        Files.write(ARQUIVO, linhas, StandardCharsets.UTF_8);
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        List<Contato> contatos = carregar();
        while (true) {
            System.out.println();
            System.out.println("1 - Adicionar");
            System.out.println("2 - Listar");
            System.out.println("3 - Buscar");
            System.out.println("4 - Remover");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            String opcao = sc.nextLine().trim();
            if (opcao.equals("1")) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Telefone: ");
                String telefone = sc.nextLine();
                System.out.print("E-mail: ");
                String email = sc.nextLine();
                contatos.add(new Contato(nome, telefone, email));
                salvar(contatos);
                System.out.println("Contato adicionado");
            } else if (opcao.equals("2")) {
                if (contatos.isEmpty()) {
                    System.out.println("Agenda vazia");
                }
                for (Contato c : contatos) {
                    System.out.println(c);
                }
            } else if (opcao.equals("3")) {
                System.out.print("Nome para buscar: ");
                String busca = sc.nextLine().toLowerCase();
                boolean achou = false;
                for (Contato c : contatos) {
                    if (c.nome.toLowerCase().contains(busca)) {
                        System.out.println(c);
                        achou = true;
                    }
                }
                if (!achou) {
                    System.out.println("Nenhum contato encontrado");
                }
            } else if (opcao.equals("4")) {
                System.out.print("Nome para remover: ");
                String nome = sc.nextLine();
                if (contatos.removeIf(c -> c.nome.equalsIgnoreCase(nome))) {
                    salvar(contatos);
                    System.out.println("Contato removido");
                } else {
                    System.out.println("Contato não encontrado");
                }
            } else if (opcao.equals("0")) {
                break;
            } else {
                System.out.println("Opção inválida");
            }
        }
    }
}

class Contato {
    final String nome;
    final String telefone;
    final String email;

    Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    @Override
    public String toString() {
        return nome + " | " + telefone + " | " + email;
    }
}
