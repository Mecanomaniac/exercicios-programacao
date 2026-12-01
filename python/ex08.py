# Leia o preço de um produto e o valor pago; mostre o troco.

preco = float(input("Preço do produto: "))
pago = float(input("Valor pago: "))
if pago < preco:
    print(f"Faltam R$ {preco - pago:.2f}")
else:
    print(f"Troco: R$ {pago - preco:.2f}")
