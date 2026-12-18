public class Main {

    public static void main(String[] args) {

        // Criando os objetos
        Heroi heroi1 = new Heroi("Gandalf", 100, "mago");
        Heroi heroi2 = new Heroi("Aragorn", 35, "guerreiro");
        Heroi heroi3 = new Heroi("Lee", 28, "monge");
        Heroi heroi4 = new Heroi("Hattori", 30, "ninja");

        // Executando os ataques
        heroi1.atacar();
        heroi2.atacar();
        heroi3.atacar();
        heroi4.atacar();
    }
}
