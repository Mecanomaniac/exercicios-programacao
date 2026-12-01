# Calcule N! com uma função recursiva.

def fatorial(n):
    if n <= 1:
        return 1
    return n * fatorial(n - 1)


n = int(input("N: "))
print(f"{n}! = {fatorial(n)}")
