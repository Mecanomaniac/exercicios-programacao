# Leia 10 números para uma lista e mostre o maior, o menor e a média.

numeros = []
for i in range(10):
    numeros.append(float(input(f"Número {i + 1}: ")))
print("Maior:", max(numeros))
print("Menor:", min(numeros))
print(f"Média: {sum(numeros) / len(numeros):.2f}")
