# Crie uma função que recebe um CPF (texto) e diz se ele é válido pelos
# dígitos verificadores.

def cpf_valido(cpf):
    digitos = [int(c) for c in cpf if c.isdigit()]
    if len(digitos) != 11 or len(set(digitos)) == 1:
        return False
    for tamanho in (9, 10):
        soma = 0
        for i in range(tamanho):
            soma += digitos[i] * (tamanho + 1 - i)
        verificador = soma * 10 % 11 % 10
        if verificador != digitos[tamanho]:
            return False
    return True


cpf = input("CPF: ")
if cpf_valido(cpf):
    print("CPF válido")
else:
    print("CPF inválido")
