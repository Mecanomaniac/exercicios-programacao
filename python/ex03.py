# Leia dois números e mostre soma, subtração, multiplicação e divisão.

a = float(input("Primeiro número: "))
b = float(input("Segundo número: "))
print("Soma:", a + b)
print("Subtração:", a - b)
print("Multiplicação:", a * b)
if b != 0:
    print("Divisão:", a / b)
else:
    print("Divisão: impossível dividir por zero")
