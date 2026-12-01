# Mostre os N primeiros termos da sequência de Fibonacci.

n = int(input("Quantos termos: "))
a, b = 0, 1
termos = []
for _ in range(n):
    termos.append(a)
    a, b = b, a + b
print(*termos)
