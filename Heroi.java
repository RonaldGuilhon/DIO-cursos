public class Heroi {

    // Atributos
    private String nome;
    private int idade;
    private String tipo;

    // Construtor
    public Heroi(String nome, int idade, String tipo) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
    }

    // Método atacar
    public void atacar() {

        String ataque;

        switch (tipo.toLowerCase()) {
            case "mago":
                ataque = "magia";
                break;

            case "guerreiro":
                ataque = "espada";
                break;

            case "monge":
                ataque = "artes marciais";
                break;

            case "ninja":
                ataque = "shuriken";
                break;

            default:
                ataque = "ataque desconhecido";
                break;
        }

        System.out.println("o " + tipo + " atacou usando " + ataque);
    }
}
