# Desafio: Classificador de Nível de Herói

Desafio da plataforma [DIO](https://www.dio.me/) — **Formação Lógica de Programação**.

## Objetivo

Dado o **nome** e a **quantidade de XP** de um herói, classificar seu nível e exibir a mensagem:

```
O Heroi de nome {nome} esta no nivel de {nivel}
```

## Regras de classificação

| XP | Nível |
|---|---|
| menor que 1.000 | Ferro |
| 1.001 a 2.000 | Bronze |
| 2.001 a 5.000 | Prata |
| 5.001 a 7.000 | Ouro |
| 7.001 a 8.000 | Platina |
| 8.001 a 9.000 | Ascendente |
| 9.001 a 10.000 | Imortal |
| maior ou igual a 10.001 | Radiante |

## Conceitos utilizados

- Variáveis
- Operadores
- Laços de repetição (`do/while`)
- Estruturas de decisão (`if/else if/else`)

## Como executar

Requer JDK instalado.

```bash
javac ClassificadorNivelHeroi.java
java ClassificadorNivelHeroi
```

### Exemplo de uso

```
Informe o nome do heroi: Ana
Informe a quantidade de XP: 7500
O Heroi de nome Ana esta no nivel de Platina

Deseja classificar outro heroi? (s/n): n
```
