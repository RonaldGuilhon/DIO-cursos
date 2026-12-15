// Desafios JavaScript na DIO tem funções "gets" e "print" acessíveis globalmente:
// - "gets" : lê UMA linha com dado(s) de entrada (inputs) do usuário;
// - "print": imprime um texto de saída (output), pulando linha.

// Para converter os valores inseridos na entrada, utilizamos a função JavaScript
// parseInt() que converte a parte inicial da string em um número inteiro.
let num1 = parseInt(gets());
let num2 = parseInt(gets());

// Cálculo do XP ganho: nível do monstro * dificuldade da batalha * 100
const xpGanho = num1 * num2 * 100;

// Imprime a quantidade de XP ganho
print("Voce ganhou " + xpGanho + " XP!");
