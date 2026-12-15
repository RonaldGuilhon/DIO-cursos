# Coleta de Tesouros no Dungeon

Desafio de código do curso **Formação Lógica de Programação** da [DIO](https://www.dio.me/), em **JavaScript**.

O programa percorre as salas de uma masmorra e verifica se cada sala contém um tesouro ou um monstro, exibindo a mensagem correspondente.

## Entrada

Um número inteiro representando o total de salas do dungeon.

## Regras

- Salas com tesouro: `[2, 4, 7]`
- Salas com monstro: `[3, 6, 8]`

## Saída

- `Tesouro na sala X!` quando a sala tiver tesouro.
- `Monstro na sala X!` quando a sala tiver monstro.

## Exemplos

| Entrada | Saída |
|---|---|
| 3 | Tesouro na sala 2!<br>Monstro na sala 3! |
| 4 | Tesouro na sala 2!<br>Monstro na sala 3!<br>Tesouro na sala 4! |
| 2 | Tesouro na sala 2! |

## Observação

As funções `gets()` e `print()` são fornecidas pelo ambiente da DIO. O arquivo `index.js` está no formato aceito pela plataforma.
