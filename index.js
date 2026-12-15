// Desafios JavaScript na DIO tem funções "gets" e "print" acessíveis globalmente:
// - "gets" : lê UMA linha com dado(s) de entrada (inputs) do usuário;
// - "print": imprime um texto de saída (output), pulando linha.

// Entrada de dados. O parseInt() converte o valor de entrada (String) para numérico (int).
const totalSalas = parseInt(gets());

// Salas com tesouro e com monstro (valores predefinidos):
const salasComTesouro = [2, 4, 7];
const salasComMonstro = [3, 6, 8];

// Percorre cada sala da masmorra:
for (let sala = 1; sala <= totalSalas; sala++) {
    // .includes() verifica se a sala atual está presente nos arrays:
    const temTesouro = salasComTesouro.includes(sala);
    const temMonstro = salasComMonstro.includes(sala);

    if (temTesouro) {
        print("Tesouro na sala " + sala + "!");
    } else if (temMonstro) {
        print("Monstro na sala " + sala + "!");
    }
}
