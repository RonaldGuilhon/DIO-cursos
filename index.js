// Desafios JavaScript na DIO tem funções "gets" e "print" acessíveis globalmente:
// - "gets" : lê UMA linha com dado(s) de entrada (inputs) do usuário;
// - "print": imprime um texto de saída (output), pulando linha.

// Entrada de dados. O parseInt() converte os valores de entrada (String) para numérico (int).
let escolhaDoTreinador = parseInt(gets());
let pokemonEscolhido;

// Condições para identificar o Pokemon escolhido:
// 1 = Bulbasaur | 2 = Charmander | 4 = Pikachu | 5 = Mewtwo
if (escolhaDoTreinador === 1) {
    pokemonEscolhido = "Bulbasaur";
} else if (escolhaDoTreinador === 2) {
    pokemonEscolhido = "Charmander";
} else if (escolhaDoTreinador === 4) {
    pokemonEscolhido = "Pikachu";
} else {
    pokemonEscolhido = "Mewtwo";
}

// Imprime o Pokemon escolhido:
if (pokemonEscolhido) {
    print("Voce escolheu o " + pokemonEscolhido + " como seu Pokemon inicial.");
}
