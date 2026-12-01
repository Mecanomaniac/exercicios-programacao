# Programa com menu (adicionar, listar, buscar, remover, sair) que guarda
# contatos (nome, telefone, e-mail) usando uma classe Contato e salva tudo em
# um arquivo de texto para não perder ao fechar.

import os

ARQUIVO = "contatos.txt"


class Contato:
    def __init__(self, nome, telefone, email):
        self.nome = nome
        self.telefone = telefone
        self.email = email

    def __str__(self):
        return f"{self.nome} | {self.telefone} | {self.email}"


def carregar():
    contatos = []
    if os.path.exists(ARQUIVO):
        with open(ARQUIVO, encoding="utf-8") as f:
            for linha in f:
                partes = linha.rstrip("\n").split(";")
                if len(partes) == 3:
                    contatos.append(Contato(*partes))
    return contatos


def salvar(contatos):
    with open(ARQUIVO, "w", encoding="utf-8") as f:
        for c in contatos:
            f.write(f"{c.nome};{c.telefone};{c.email}\n")


contatos = carregar()
while True:
    print()
    print("1 - Adicionar")
    print("2 - Listar")
    print("3 - Buscar")
    print("4 - Remover")
    print("0 - Sair")
    opcao = input("Opção: ")
    if opcao == "1":
        nome = input("Nome: ")
        telefone = input("Telefone: ")
        email = input("E-mail: ")
        contatos.append(Contato(nome, telefone, email))
        salvar(contatos)
        print("Contato adicionado")
    elif opcao == "2":
        if not contatos:
            print("Agenda vazia")
        for c in contatos:
            print(c)
    elif opcao == "3":
        busca = input("Nome para buscar: ").lower()
        achados = [c for c in contatos if busca in c.nome.lower()]
        if not achados:
            print("Nenhum contato encontrado")
        for c in achados:
            print(c)
    elif opcao == "4":
        nome = input("Nome para remover: ").lower()
        restantes = [c for c in contatos if c.nome.lower() != nome]
        if len(restantes) == len(contatos):
            print("Contato não encontrado")
        else:
            contatos = restantes
            salvar(contatos)
            print("Contato removido")
    elif opcao == "0":
        break
    else:
        print("Opção inválida")
