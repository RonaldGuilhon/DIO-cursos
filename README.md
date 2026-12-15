# DIO-cursos

Repositório com as atividades, desafios e projetos dos cursos da [DIO](https://www.dio.me/).

Cada projeto/desafio fica em sua **própria branch** (branch órfã), para poder ser compartilhado de forma independente.

## Desafios

| Curso | Desafio | Linguagem | Branch |
|---|---|---|---|
| Formação Lógica de Programação | Classificador de Nível de Herói | Java | [`desafio/classificador-nivel-heroi`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/classificador-nivel-heroi) |
| Formação Lógica de Programação | Calculadora de Partidas Rankeadas | Java | [`desafio/calculadora-partidas-rankeadas`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/calculadora-partidas-rankeadas) |
| Formação Lógica de Programação | Jornada do Herói | JavaScript | [`desafio/jornada-do-heroi`](https://github.com/RonaldGuilhon/DIO-cursos/tree/desafio/jornada-do-heroi) |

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
