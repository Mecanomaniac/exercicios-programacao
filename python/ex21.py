# Leia um número e mostre a tabuada dele de 1 a 10.

n = int(input("Número: "))
for i in range(1, 11):
    print(f"{n} x {i} = {n * i}")
