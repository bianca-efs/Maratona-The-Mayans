# Problema A — The Mayans
### Maratona de Programação InterFatecs 2025

> *"A civilização maia, uma das culturas mais fascinantes da história, floresceu na Mesoamérica por mais de 3.000 anos."*

---

## Contexto

Os maias possuíam um sistema numérico **vigesimal (base 20)**, altamente sofisticado, combinando três símbolos básicos para representar qualquer número:

| Símbolo | Representa | Valor |
|---|---|---|
| `.` (ponto) | Um ponto maia | 1 |
| `-` (hífen) | Uma barra maia | 5 |
| `*` (asterisco) | Concha (zero) | 0 |

Números maiores que 19 são escritos com **notação posicional vertical**, usando potências de 20 — da mesma forma que usamos potências de 10 no sistema decimal.

---

## Problema

Converta números escritos no sistema maia (representados por pontos, hífens e asteriscos) para o sistema **decimal**.

- Os dígitos maias são lidos da **esquerda para a direita** em cada linha.
- Quando há mais de um dígito, eles são separados por **um espaço em branco** e lidos de **baixo para cima** (o dígito mais à esquerda é o menos significativo).
- A entrada termina quando o **zero maia** (`*`) é encontrado — e ele também deve ser convertido e impresso.

---

## Entrada

- Várias linhas, cada uma contendo uma sequência válida de símbolos maias.
- Cada linha tem no máximo **8 símbolos** (dígitos separados por espaço).
- A entrada termina com um asterisco isolado (`*`).

> Valor decimal máximo possível: **20⁸ − 1 = 25.599.999.999**

## Saída

- Para cada linha de entrada, imprima o valor decimal correspondente.
- A saída termina com `0` (conversão do asterisco final), seguido de nova linha.

---

## Exemplos

### Exemplo 1

**Entrada:**
```
. --..
-. -- --....
. * * -...
....
. . . .
---
- - -
-. -. -. -. -. -. -. -.
*
```

**Saída:**
```
32
2614
8008
4
8421
15
2105
8084210526
0
```

---

## Como decodificar um dígito maia

Cada dígito é uma sequência de pontos (`.`) e hífens (`-`):

- Conte os **hífens** → multiplique por **5**
- Conte os **pontos** → some diretamente
- `*` → valor **0**

**Exemplo:** `-..` = 1 barra + 2 pontos = 5 + 2 = **7**

### Montando o número final

Com os dígitos decodificados `d₀, d₁, d₂, ...` (da esquerda = menos significativo para a direita = mais significativo):

```
valor = d₀ × 20⁰ + d₁ × 20¹ + d₂ × 20² + ...
```
---

## Pontos de atenção

- O `*` isolado **não encerra sem imprimir** — ele deve ser convertido para `0` e então a execução termina.
- A ordem dos dígitos é **inversa** à leitura: o primeiro token na linha corresponde à **menor potência** de 20.
- O valor máximo (20⁸ − 1) ultrapassa o limite de `int` de 32 bits — use `long` (Java/C) ou `long long` (C++). Em Python não há problema.

---

## Competição

| Info | Detalhe |
|---|---|
| Evento | Maratona de Programação InterFatecs 2025 |
| Problema | A — The Mayans |
| Autor | Prof. Me. Sérgio Luiz Banin (Fatec São Paulo) |
| Tema | Sistema numérico maia — base 20 |

---

## Referências

- [Sistema numérico maia — Wikipedia](https://pt.wikipedia.org/wiki/Numera%C3%A7%C3%A3o_maia)
- [Numeral System — Base 20 (Vigesimal)](https://en.wikipedia.org/wiki/Vigesimal)
