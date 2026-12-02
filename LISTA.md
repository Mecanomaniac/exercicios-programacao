# Lista de Exercícios — Python e Java

50 exercícios em ordem de dificuldade. Faça cada um **nas duas linguagens**:

- Python: `python/ex01.py`, `python/ex02.py`, …
- Java: `java/Ex01.java`, `java/Ex02.java`, …

Como rodar:

```bash
python3 python/ex01.py
java java/Ex01.java        # Java 11+ roda o arquivo direto, sem compilar antes
```

No IntelliJ: abra esta pasta (`File → Open`), abra um `ExNN.java` e clique na seta verde ao lado do `main`. A saída e a digitação ficam no painel **Run** embaixo.

As resoluções estão guardadas no branch `resolucoes` (`git show resolucoes:java/Ex01.java`). Tente antes de olhar!

Leitura do teclado: em Python use `input()`; em Java use `Scanner sc = new Scanner(System.in);`.

---

## Nível 1 — Básico (entrada, saída e contas)

1. **Olá, nome** — Leia o nome da pessoa e mostre `Olá, <nome>!`.
2. **Soma** — Leia dois números inteiros e mostre a soma.
3. **Quatro operações** — Leia dois números e mostre soma, subtração, multiplicação e divisão.
4. **Média** — Leia três notas e mostre a média com duas casas decimais.
5. **Antecessor e sucessor** — Leia um inteiro e mostre o anterior e o próximo.
6. **Celsius → Fahrenheit** — Leia uma temperatura em °C e converta (`F = C × 9/5 + 32`).
7. **Área do círculo** — Leia o raio e mostre a área (`π × r²`).
8. **Troco** — Leia o preço de um produto e o valor pago; mostre o troco.
9. **Segundos** — Leia uma quantidade de segundos e mostre em `horas:minutos:segundos`.
10. **Desconto** — Leia um preço e mostre o valor com 15% de desconto.

## Nível 2 — Condicionais

11. **Par ou ímpar** — Leia um número e diga se é par ou ímpar.
12. **Maior de dois** — Leia dois números e mostre o maior (ou diga que são iguais).
13. **Maior de três** — Leia três números e mostre o maior, sem usar `max`.
14. **Aprovado?** — Leia a média: ≥ 7 aprovado, entre 5 e 6.9 recuperação, < 5 reprovado.
15. **Ano bissexto** — Leia um ano e diga se é bissexto (divisível por 4 e não por 100, ou divisível por 400).
16. **IMC** — Leia peso e altura, calcule o IMC e mostre a faixa (abaixo, normal, sobrepeso, obesidade).
17. **Triângulo** — Leia três lados: diga se formam triângulo e se é equilátero, isósceles ou escaleno.
18. **Calculadora** — Leia dois números e um operador (`+ - * /`) e mostre o resultado. Trate a divisão por zero.

## Nível 3 — Laços de repetição

19. **Contagem** — Mostre os números de 1 a 100.
20. **Contagem regressiva** — Leia N e conte de N até 0, depois mostre `Fogo!`.
21. **Tabuada** — Leia um número e mostre a tabuada dele de 1 a 10.
22. **Soma até N** — Leia N e mostre a soma de 1 até N.
23. **Fatorial** — Leia N e mostre N! usando laço.
24. **Primo** — Leia um número e diga se ele é primo.
25. **Primos até N** — Mostre todos os números primos de 2 até N.
26. **Fibonacci** — Mostre os N primeiros termos da sequência de Fibonacci.
27. **Adivinhe o número** — O programa sorteia de 1 a 100; o usuário chuta até acertar, com dicas "maior"/"menor" e a contagem de tentativas.
28. **Soma até zero** — Leia números até o usuário digitar 0; mostre a soma, a quantidade e a média.

## Nível 4 — Textos (strings)

29. **Inverter** — Leia uma palavra e mostre-a ao contrário.
30. **Palíndromo** — Diga se uma frase é palíndromo, ignorando espaços e maiúsculas ("Socorram me subi no onibus em Marrocos").
31. **Vogais** — Conte quantas vogais há em uma frase.
32. **Contar palavras** — Leia uma frase e mostre quantas palavras ela tem.
33. **Maiúsculas** — Mostre a frase em maiúsculas, em minúsculas e com a primeira letra de cada palavra maiúscula.
34. **Cifra de César** — Leia um texto e um deslocamento e codifique cada letra (A + 3 = D). Faça também a decodificação.
35. **Anagrama** — Leia duas palavras e diga se são anagramas ("amor" e "roma").

## Nível 5 — Listas e vetores

36. **Dez números** — Leia 10 números para uma lista e mostre o maior, o menor e a média.
37. **Pares e ímpares** — Leia 10 números e separe-os em duas listas: pares e ímpares.
38. **Ordenação manual** — Ordene uma lista de números **sem** usar `sort` (implemente o Bubble Sort).
39. **Busca** — Dada uma lista de nomes, leia um nome e diga em que posição ele está (ou que não existe).
40. **Remover repetidos** — Leia números e mostre a lista sem repetidos, mantendo a ordem.
41. **Matriz 3×3** — Leia uma matriz 3×3 e mostre a soma da diagonal principal e a matriz transposta.
42. **Frequência** — Leia uma frase e mostre quantas vezes cada letra aparece (use `dict` em Python e `HashMap` em Java).

## Nível 6 — Funções e recursão

43. **Funções de conversão** — Crie funções `celsiusParaFahrenheit`, `kmParaMilhas` e `reaisParaDolares` e um menu para escolher qual usar.
44. **Fatorial recursivo** — Calcule N! com uma função recursiva.
45. **MDC** — Calcule o máximo divisor comum de dois números com o algoritmo de Euclides (recursivo).
46. **Validar CPF** — Crie uma função que recebe um CPF (texto) e diz se ele é válido pelos dígitos verificadores.

## Nível 7 — Orientação a objetos

47. **Classe Retângulo** — Crie a classe `Retangulo` com largura e altura e métodos `area()` e `perimetro()`.
48. **Conta bancária** — Crie a classe `ContaBancaria` com titular e saldo e métodos `depositar`, `sacar` (sem deixar o saldo negativo) e `extrato`.
49. **Herança** — Crie a classe `Animal` com o método `falar()` e as subclasses `Cachorro` e `Gato`, cada uma com sua própria fala. Coloque vários animais numa lista e faça todos falarem.
50. **Projeto final: agenda de contatos** — Programa com menu (adicionar, listar, buscar, remover, sair) que guarda contatos (nome, telefone, e-mail) usando uma classe `Contato` e salva tudo em um arquivo de texto para não perder ao fechar.

---

### Dicas

- Comece sempre pela versão em Python, que é mais curta, e depois traduza para Java. Comparar as duas ensina muito.
- Em Java, o nome da classe precisa ser igual ao nome do arquivo (`public class Ex01` dentro de `Ex01.java`).
- Teste com valores "chatos": zero, negativos, texto vazio.
