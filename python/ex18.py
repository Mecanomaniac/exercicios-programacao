# Leia dois números e um operador (+ - * /) e mostre o resultado. Trate a
# divisão por zero.

a = float(input("Primeiro número: "))
op = input("Operador (+ - * /): ").strip()
b = float(input("Segundo número: "))
if op == "+":
    print("Resultado:", a + b)
elif op == "-":
    print("Resultado:", a - b)
elif op == "*":
    print("Resultado:", a * b)
elif op == "/":
    if b == 0:
        print("Erro: divisão por zero")
    else:
        print("Resultado:", a / b)
else:
    print("Operador inválido")
