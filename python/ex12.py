# Leia dois números e mostre o maior (ou diga que são iguais).

a = float(input("Primeiro número: "))
b = float(input("Segundo número: "))
if a > b:
    print("Maior:", a)
elif b > a:
    print("Maior:", b)
else:
    print("Os números são iguais")
