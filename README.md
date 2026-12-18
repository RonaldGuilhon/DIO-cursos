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
- `Main.java` — programa interativo: lê o nome, a idade e a classe do herói e pergunta se ele deseja atacar

## Como executar

```bash
javac Heroi.java Main.java
java Main
```

O programa pede, em sequência: **nome**, **idade**, **classe** (1-mago, 2-guerreiro, 3-monge, 4-ninja) e se **deseja atacar** (`sim`/`nao`). Respondendo `sim`, o herói ataca; respondendo `nao`, aparece a mensagem "Voce nao tem escolha!" e o ataque acontece mesmo assim.

### Exemplo de uso

```
Digite o nome do heroi: Merlin
Digite a idade do heroi: 120
Escolha a classe do heroi:
1 - mago
2 - guerreiro
3 - monge
4 - ninja
Opcao: 1
Deseja atacar? (sim/nao): sim
o mago atacou usando magia
```

## Conceitos aplicados

Variáveis, operadores, estruturas de decisão (`switch`) e classes/objetos (`Heroi` com atributos, construtor e métodos).
