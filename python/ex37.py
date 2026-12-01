# Leia 10 números e separe-os em duas listas: pares e ímpares.

pares = []
impares = []
for i in range(10):
    n = int(input(f"Número {i + 1}: "))
    if n % 2 == 0:
        pares.append(n)
    else:
        impares.append(n)
print("Pares:", pares)
print("Ímpares:", impares)
