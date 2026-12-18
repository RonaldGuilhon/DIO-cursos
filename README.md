# Escrevendo as Classes de um Jogo

Desafio de projeto do curso **Formação Lógica de Programação** da [DIO](https://www.dio.me/), em **Java**.

Classe genérica `Heroi` que representa um herói de aventura, com as propriedades **nome**, **idade** e **tipo** (guerreiro, mago, monge, ninja), e um método `atacar()`.

## O método `atacar()`

Exibe a mensagem: `o {tipo} atacou usando {ataque}`, onde o ataque varia conforme o tipo:

| Tipo | Ataque |
|---|---|
| mago | magia |
| guerreiro | espada |
| monge | artes marciais |
| ninja | shuriken |

## Saída (exemplo)

```
o mago atacou usando magia
o guerreiro atacou usando espada
o monge atacou usando artes marciais
o ninja atacou usando shuriken
```

## Arquivos

- `Heroi.java` — classe `Heroi` (atributos, construtor e método `atacar()`)
- `Main.java` — classe de teste que cria os heróis e executa os ataques

## Como executar

```bash
javac Heroi.java Main.java
java Main
```

## Conceitos aplicados

Variáveis, operadores, estruturas de decisão (`switch`) e classes/objetos (`Heroi` com atributos, construtor e métodos).
