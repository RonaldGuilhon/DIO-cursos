// Desafios JavaScript na DIO tem funções "gets" e "print" acessíveis globalmente:
// - "gets" : lê UMA linha com dado(s) de entrada (inputs) do usuário;
// - "print": imprime um texto de saída (output), pulando linha.

// Lê a quantidade de golpes informada pelo usuário.
// O parseInt() converte o valor de entrada (String) para numérico (int).
const quantidadeGolpes = parseInt(gets());

// Tipos de minérios obtidos a cada golpe:
let minerais = ["Carvao", "Ferro", "Diamante", "Pedra"];

// Loop para cada golpe, de 1 até a quantidade informada:
for (let i = 1; i <= quantidadeGolpes; i++) {
  // (i - 1) faz o primeiro golpe usar o índice 0,
  // e o operador % mantém o índice dentro do tamanho do array:
  let minaIndex = (i - 1) % minerais.length;

  // Exibe o número do golpe e o minério obtido:
  print(i + ": " + minerais[minaIndex]);
}
