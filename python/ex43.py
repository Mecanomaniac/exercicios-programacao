# Crie funções celsiusParaFahrenheit, kmParaMilhas e reaisParaDolares e um
# menu para escolher qual usar.

COTACAO_DOLAR = 5.30


def celsius_para_fahrenheit(c):
    return c * 9 / 5 + 32


def km_para_milhas(km):
    return km / 1.609


def reais_para_dolares(reais):
    return reais / COTACAO_DOLAR


print("1 - Celsius para Fahrenheit")
print("2 - Km para milhas")
print("3 - Reais para dólares")
opcao = input("Opção: ")
valor = float(input("Valor: "))
if opcao == "1":
    print(f"{celsius_para_fahrenheit(valor):.2f} °F")
elif opcao == "2":
    print(f"{km_para_milhas(valor):.2f} milhas")
elif opcao == "3":
    print(f"US$ {reais_para_dolares(valor):.2f}")
else:
    print("Opção inválida")
