# Leia uma frase e mostre quantas vezes cada letra aparece (use dict em Python
# e HashMap em Java).

frase = input("Frase: ")
frequencia = {}
for c in frase.lower():
    if c.isalpha():
        frequencia[c] = frequencia.get(c, 0) + 1
for letra in sorted(frequencia):
    print(f"{letra}: {frequencia[letra]}")
