# Leia N e mostre a soma de 1 até N.

n = int(input("N: "))
soma = 0
for i in range(1, n + 1):
    soma += i
print("Soma:", soma)
