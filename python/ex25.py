# Mostre todos os números primos de 2 até N.

n = int(input("N: "))
primos = []
for numero in range(2, n + 1):
    primo = True
    i = 2
    while i * i <= numero:
        if numero % i == 0:
            primo = False
            break
        i += 1
    if primo:
        primos.append(numero)
print(*primos)
