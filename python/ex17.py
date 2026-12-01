# Leia três lados: diga se formam triângulo e se é equilátero, isósceles ou
# escaleno.

a = float(input("Lado A: "))
b = float(input("Lado B: "))
c = float(input("Lado C: "))
if a < b + c and b < a + c and c < a + b:
    if a == b == c:
        print("Triângulo equilátero")
    elif a == b or a == c or b == c:
        print("Triângulo isósceles")
    else:
        print("Triângulo escaleno")
else:
    print("Esses lados não formam um triângulo")
