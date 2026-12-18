public class Heroi {

    private String nome;
    private int idade;
    private String tipo;

    public Heroi(String nome, int idade, String tipo) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
    }

    public void atacar() {
        String ataque;
        if (tipo.equalsIgnoreCase("mago")) {
            ataque = "magia";
        } else if (tipo.equalsIgnoreCase("guerreiro")) {
            ataque = "espada";
        } else if (tipo.equalsIgnoreCase("monge")) {
            ataque = "artes marciais";
        } else if (tipo.equalsIgnoreCase("ninja")) {
            ataque = "shuriken";
        } else {
            ataque = "um ataque desconhecido";
        }
        System.out.println("o " + tipo + " atacou usando " + ataque);
    }

    public static void main(String[] args) {
        Heroi mago = new Heroi("Merlin", 120, "mago");
        Heroi guerreiro = new Heroi("Aragorn", 35, "guerreiro");
        Heroi monge = new Heroi("Lee", 28, "monge");
        Heroi ninja = new Heroi("Hanzo", 30, "ninja");

        mago.atacar();
        guerreiro.atacar();
        monge.atacar();
        ninja.atacar();
    }
}
