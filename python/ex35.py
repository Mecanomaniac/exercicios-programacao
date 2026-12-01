# Leia duas palavras e diga se são anagramas ("amor" e "roma").

a = input("Primeira palavra: ").lower().replace(" ", "")
b = input("Segunda palavra: ").lower().replace(" ", "")
if sorted(a) == sorted(b):
    print("São anagramas")
else:
    print("Não são anagramas")
