# Crie a classe Retangulo com largura e altura e métodos area() e perimetro().

class Retangulo:
    def __init__(self, largura, altura):
        self.largura = largura
        self.altura = altura

    def area(self):
        return self.largura * self.altura

    def perimetro(self):
        return 2 * (self.largura + self.altura)


largura = float(input("Largura: "))
altura = float(input("Altura: "))
r = Retangulo(largura, altura)
print("Área:", r.area())
print("Perímetro:", r.perimetro())
