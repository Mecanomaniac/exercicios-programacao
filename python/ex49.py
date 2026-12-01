# Crie a classe Animal com o método falar() e as subclasses Cachorro e Gato,
# cada uma com sua própria fala. Coloque vários animais numa lista e faça
# todos falarem.

class Animal:
    def __init__(self, nome):
        self.nome = nome

    def falar(self):
        return "..."


class Cachorro(Animal):
    def falar(self):
        return "Au au!"


class Gato(Animal):
    def falar(self):
        return "Miau!"


animais = [Cachorro("Rex"), Gato("Mimi"), Cachorro("Bidu"), Gato("Frajola")]
for animal in animais:
    print(f"{animal.nome}: {animal.falar()}")
