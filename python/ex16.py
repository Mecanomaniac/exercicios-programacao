# Leia peso e altura, calcule o IMC e mostre a faixa (abaixo, normal,
# sobrepeso, obesidade).

peso = float(input("Peso (kg): "))
altura = float(input("Altura (m): "))
imc = peso / altura ** 2
if imc < 18.5:
    faixa = "abaixo do peso"
elif imc < 25:
    faixa = "peso normal"
elif imc < 30:
    faixa = "sobrepeso"
else:
    faixa = "obesidade"
print(f"IMC: {imc:.1f} ({faixa})")
