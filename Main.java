import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nome
        System.out.print("Digite o nome do heroi: ");
        String nome = scanner.nextLine();

        // Idade
        System.out.print("Digite a idade do heroi: ");
        int idade = scanner.nextInt();

        // Classe
        System.out.println("Escolha a classe do heroi:");
        System.out.println("1 - mago");
        System.out.println("2 - guerreiro");
        System.out.println("3 - monge");
        System.out.println("4 - ninja");
        System.out.print("Opcao: ");
        int opcao = scanner.nextInt();

        String tipo;
        switch (opcao) {
            case 1:
                tipo = "mago";
                break;
            case 2:
                tipo = "guerreiro";
                break;
            case 3:
                tipo = "monge";
                break;
            case 4:
                tipo = "ninja";
                break;
            default:
                tipo = "desconhecido";
                break;
        }

        // Cria o heroi
        Heroi heroi = new Heroi(nome, idade, tipo);

        // Pergunta se deseja atacar
        scanner.nextLine(); // consome o Enter pendente
        System.out.print("Deseja atacar? (sim/nao): ");
        String resposta = scanner.nextLine();

        if (resposta.equalsIgnoreCase("sim")) {
            heroi.atacar();
        } else {
            System.out.println("Voce nao tem escolha!");
            heroi.atacar();
        }

        scanner.close();
    }
}
