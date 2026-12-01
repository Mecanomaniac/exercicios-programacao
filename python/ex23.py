# Leia N e mostre N! usando laço.

n = int(input("N: "))
fatorial = 1
for i in range(2, n + 1):
    fatorial *= i
print(f"{n}! = {fatorial}")
