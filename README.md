# Gerenciamento de Itens Mágicos

Desafio de código do curso **Formação Lógica de Programação** da [DIO](https://www.dio.me/), em **JavaScript**.

O programa cria um item mágico personalizado a partir do tipo, do dano e da resistência informados, exibindo seus atributos e o dano causado em combate.

## Entrada

Três linhas:

1. Tipo do item (por exemplo, `Espada`, `Cajado`, `Arco` ou `arma`).
2. Dano do item (número inteiro).
3. Resistência do item (número inteiro).

## Saída

```
Tipo: <tipo>
Dano: <dano>
Resistencia: <resistencia>
Dano em combate: <dano em combate>
```

O dano em combate é `dano * 2` quando o tipo é `arma`; caso contrário, é o próprio `dano`.

## Exemplos

| Entrada | Saída |
|---|---|
| Espada<br>200<br>300 | Tipo: Espada<br>Dano: 200<br>Resistencia: 300<br>Dano em combate: 200 |
| Cajado<br>600<br>800 | Tipo: Cajado<br>Dano: 600<br>Resistencia: 800<br>Dano em combate: 600 |
| Arco<br>900<br>500 | Tipo: Arco<br>Dano: 900<br>Resistencia: 500<br>Dano em combate: 900 |

## Observação

As funções `gets()` e `print()` são fornecidas pelo ambiente da DIO. O arquivo `index.js` está no formato aceito pela plataforma.
