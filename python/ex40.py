# Leia números e mostre a lista sem repetidos, mantendo a ordem.

numeros = [int(x) for x in input("Números separados por espaço: ").split()]
sem_repetidos = []
for n in numeros:
    if n not in sem_repetidos:
        sem_repetidos.append(n)
print("Sem repetidos:", sem_repetidos)
