# O programa sorteia de 1 a 100; o usuário chuta até acertar, com dicas
# "maior"/"menor" e a contagem de tentativas.

import random

secreto = random.randint(1, 100)
tentativas = 0
while True:
    chute = int(input("Seu chute (1 a 100): "))
    tentativas += 1
    if chute < secreto:
        print("É maior!")
    elif chute > secreto:
        print("É menor!")
    else:
        print(f"Acertou em {tentativas} tentativas!")
        break
