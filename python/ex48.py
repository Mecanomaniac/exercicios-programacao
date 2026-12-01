# Crie a classe ContaBancaria com titular e saldo e métodos depositar, sacar
# (sem deixar o saldo negativo) e extrato.

class ContaBancaria:
    def __init__(self, titular):
        self.titular = titular
        self.saldo = 0.0
        self.historico = []

    def depositar(self, valor):
        if valor <= 0:
            print("Valor de depósito inválido")
            return
        self.saldo += valor
        self.historico.append(f"Depósito: +R$ {valor:.2f}")

    def sacar(self, valor):
        if valor <= 0 or valor > self.saldo:
            print(f"Saque de R$ {valor:.2f} negado: saldo insuficiente")
            return
        self.saldo -= valor
        self.historico.append(f"Saque:    -R$ {valor:.2f}")

    def extrato(self):
        print(f"Extrato de {self.titular}")
        for linha in self.historico:
            print(linha)
        print(f"Saldo:     R$ {self.saldo:.2f}")


conta = ContaBancaria(input("Titular: "))
conta.depositar(500)
conta.sacar(200)
conta.sacar(1000)
conta.extrato()
