import java.util.Scanner;

public class ClassificadorNivelHeroi {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar;

        do {
            System.out.print("Informe o nome do heroi: ");
            String nome = scanner.nextLine();

            System.out.print("Informe a quantidade de XP: ");
            int xp = scanner.nextInt();
            scanner.nextLine(); // consome a quebra de linha pendente

            String nivel = classificarNivel(xp);

            System.out.println("O Heroi de nome " + nome + " esta no nivel de " + nivel);

            System.out.print("\nDeseja classificar outro heroi? (s/n): ");
            continuar = scanner.nextLine();
            System.out.println();
        } while (continuar.equalsIgnoreCase("s"));

        scanner.close();
    }

    private static String classificarNivel(int xp) {
        if (xp < 1000) {
            return "Ferro";
        } else if (xp <= 2000) {
            return "Bronze";
        } else if (xp <= 5000) {
            return "Prata";
        } else if (xp <= 7000) {
            return "Ouro";
        } else if (xp <= 8000) {
            return "Platina";
        } else if (xp <= 9000) {
            return "Ascendente";
        } else if (xp <= 10000) {
            return "Imortal";
        } else {
            return "Radiante";
        }
    }
}
