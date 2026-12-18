# DIO-cursos

Repositório com as atividades, desafios e projetos dos cursos da [DIO](https://www.dio.me/).

Cada projeto/desafio fica em sua **própria branch** (branch órfã), para poder ser compartilhado de forma independente.

## Desafios

| Curso | Tipo | Desafio | Linguagem | Branch |
|---|---|---|---|---|
| Formação Lógica de Programação | Desafio de Projeto | Classificador de Nível de Herói | Java | [`desafio/classificador-nivel-heroi`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/classificador-nivel-heroi) |
| Formação Lógica de Programação | Desafio de Projeto | Calculadora de Partidas Rankeadas | Java | [`desafio/calculadora-partidas-rankeadas`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/calculadora-partidas-rankeadas) |
| Formação Lógica de Programação | Desafio de Projeto | Escrevendo as Classes de um Jogo | Java | [`desafio/escrevendo-as-classes-de-um-jogo`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/escrevendo-as-classes-de-um-jogo) |
| Formação Lógica de Programação | Desafio de Código | Jornada do Herói | JavaScript | [`desafio/jornada-do-heroi`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/jornada-do-heroi) |
| Formação Lógica de Programação | Desafio de Código | Pontos de Experiência | JavaScript | [`desafio/pontos-de-experiencia`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/pontos-de-experiencia) |
| Formação Lógica de Programação | Desafio de Código | Capturando Pokémons Iniciais | JavaScript | [`desafio/capturando-pokemons-iniciais`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/capturando-pokemons-iniciais) |
| Formação Lógica de Programação | Desafio de Código | Coleta de Tesouros no Dungeon | JavaScript | [`desafio/coleta-de-tesouros-no-dungeon`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/coleta-de-tesouros-no-dungeon) |
| Formação Lógica de Programação | Desafio de Código | Geração de Biomas em um Mundo de Blocos | JavaScript | [`desafio/geracao-de-biomas-em-um-mundo-de-blocos`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/geracao-de-biomas-em-um-mundo-de-blocos) |
| Formação Lógica de Programação | Desafio de Código | Combinando Nomes de Pokémons | JavaScript | [`desafio/combinando-nomes-de-pokemons`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/combinando-nomes-de-pokemons) |
| Formação Lógica de Programação | Desafio de Código | Gerenciamento de Itens Mágicos | JavaScript | [`desafio/gerenciamento-de-itens-magicos`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/gerenciamento-de-itens-magicos) |

## Como compartilhar um projeto

Acesse diretamente o link da branch do projeto:

```
https://github.com/RonaldGuilhon/DIO-cursos/tree/<nome-da-branch>
```

## Como adicionar um novo projeto (branch órfã)

```bash
git checkout --orphan <nome-da-branch>
git rm -rf .
# coloque os arquivos do projeto na raiz
git add .
git commit -m "feat: <descricao>"
git push -u origin <nome-da-branch>
```
