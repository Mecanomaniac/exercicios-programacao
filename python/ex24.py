# Leia um número e diga se ele é primo.

n = int(input("Número: "))
primo = n >= 2
i = 2
while i * i <= n:
    if n % i == 0:
        primo = False
        break
    i += 1
if primo:
    print(f"{n} é primo")
else:
    print(f"{n} não é primo")
