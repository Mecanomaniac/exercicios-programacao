# Leia um texto e um deslocamento e codifique cada letra (A + 3 = D). Faça
# também a decodificação.

def cifrar(texto, deslocamento):
    resultado = ""
    for c in texto:
        if "a" <= c <= "z":
            resultado += chr((ord(c) - ord("a") + deslocamento) % 26 + ord("a"))
        elif "A" <= c <= "Z":
            resultado += chr((ord(c) - ord("A") + deslocamento) % 26 + ord("A"))
        else:
            resultado += c
    return resultado


texto = input("Texto: ")
deslocamento = int(input("Deslocamento: "))
codificado = cifrar(texto, deslocamento)
print("Codificado:", codificado)
print("Decodificado:", cifrar(codificado, -deslocamento))
