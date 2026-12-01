# Leia uma matriz 3×3 e mostre a soma da diagonal principal e a matriz
# transposta.

matriz = []
for i in range(3):
    linha = []
    for j in range(3):
        linha.append(int(input(f"Posição [{i}][{j}]: ")))
    matriz.append(linha)

diagonal = 0
for i in range(3):
    diagonal += matriz[i][i]
print("Soma da diagonal principal:", diagonal)

print("Transposta:")
for j in range(3):
    print(*[matriz[i][j] for i in range(3)])
