# Leia números até o usuário digitar 0; mostre a soma, a quantidade e a média.

soma = 0
quantidade = 0
while True:
    n = float(input("Número (0 para parar): "))
    if n == 0:
        break
    soma += n
    quantidade += 1
print("Soma:", soma)
print("Quantidade:", quantidade)
if quantidade > 0:
    print(f"Média: {soma / quantidade:.2f}")
