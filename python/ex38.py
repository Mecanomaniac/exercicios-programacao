# Ordene uma lista de números **sem** usar sort (implemente o Bubble Sort).

numeros = [int(x) for x in input("Números separados por espaço: ").split()]
tamanho = len(numeros)
for i in range(tamanho - 1):
    for j in range(tamanho - 1 - i):
        if numeros[j] > numeros[j + 1]:
            numeros[j], numeros[j + 1] = numeros[j + 1], numeros[j]
print("Ordenados:", numeros)
