# Diga se uma frase é palíndromo, ignorando espaços e maiúsculas ("Socorram me
# subi no onibus em Marrocos").

frase = input("Frase: ")
limpa = "".join(c.lower() for c in frase if c.isalnum())
if limpa == limpa[::-1]:
    print("É palíndromo")
else:
    print("Não é palíndromo")
