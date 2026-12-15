# Pontos de Experiência

Desafio de código do curso **Formação Lógica de Programação** da [DIO](https://www.dio.me/), em **JavaScript**.

Programa que simula o ganho de XP ao derrotar um monstro. A quantidade de XP é calculada com base no **nível do monstro** e na **dificuldade da batalha**.

## Entrada

- Nível do monstro (inteiro)
- Dificuldade da batalha, de 1 a 100 (inteiro)

## Saída

`Voce ganhou {xpGanho} XP!`

## Lógica

`xpGanho = num1 * num2 * 100`

- `num1`: nível do monstro
- `num2`: dificuldade da batalha (1 a 100)
- `100`: multiplicador constante da escala de XP

## Exemplos

| Entrada | Saída |
|---|---|
| 45, 40 | Voce ganhou 180000 XP! |
| 41, 38 | Voce ganhou 155800 XP! |
| 15, 20 | Voce ganhou 30000 XP! |

## Observação

As funções `gets()` e `print()` são fornecidas pelo ambiente da DIO. O arquivo `index.js` está no formato aceito pela plataforma.
