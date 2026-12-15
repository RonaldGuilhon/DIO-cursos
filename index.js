// Desafios JavaScript na DIO tem funções "gets" e "print" acessíveis globalmente:
// - "gets" : lê UMA linha com dado(s) de entrada (inputs) do usuário;
// - "print": imprime um texto de saída (output), pulando linha.

// Função que combina o prefixo recebido com o sufixo "saur":
function combinandoNomesPokemons(palavra) {
  // Concatena o prefixo com o sufixo para formar o nome do Pokémon:
  var palavraPokemon = palavra + "saur";

  // Retorna o nome completo:
  return palavraPokemon;
}

// Entrada da palavra usando o gets():
var nomeEntrada = gets();

// Chama a função com o nome informado e armazena o resultado:
var palavraGerada = combinandoNomesPokemons(nomeEntrada);

// Exibe a palavra gerada:
print(palavraGerada);
