# Dada uma lista de nomes, leia um nome e diga em que posição ele está (ou que
# não existe).

nomes = ["Ana", "Bruno", "Carla", "Diego", "Eduarda"]
busca = input("Nome: ")
for i, nome in enumerate(nomes):
    if nome.lower() == busca.lower():
        print(f"{nome} está na posição {i}")
        break
else:
    print(f"{busca} não está na lista")
