# Leia uma temperatura em °C e converta (F = C × 9/5 + 32).

c = float(input("Temperatura em °C: "))
f = c * 9 / 5 + 32
print(f"{c:.1f} °C = {f:.1f} °F")
