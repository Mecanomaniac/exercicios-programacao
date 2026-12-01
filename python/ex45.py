# Calcule o máximo divisor comum de dois números com o algoritmo de Euclides
# (recursivo).

def mdc(a, b):
    if b == 0:
        return a
    return mdc(b, a % b)


a = int(input("Primeiro número: "))
b = int(input("Segundo número: "))
print("MDC:", mdc(a, b))
