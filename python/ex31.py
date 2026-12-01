# Conte quantas vogais há em uma frase.

frase = input("Frase: ")
vogais = "aeiouáéíóúâêôãõà"
quantidade = 0
for c in frase.lower():
    if c in vogais:
        quantidade += 1
print("Vogais:", quantidade)
