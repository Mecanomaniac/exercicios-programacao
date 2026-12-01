# Leia a média: ≥ 7 aprovado, entre 5 e 6.9 recuperação, < 5 reprovado.

media = float(input("Média: "))
if media >= 7:
    print("Aprovado")
elif media >= 5:
    print("Recuperação")
else:
    print("Reprovado")
