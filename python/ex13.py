# Leia três números e mostre o maior, sem usar max.

a = float(input("Primeiro número: "))
b = float(input("Segundo número: "))
c = float(input("Terceiro número: "))
maior = a
if b > maior:
    maior = b
if c > maior:
    maior = c
print("Maior:", maior)
