import java.util.Scanner;

public class CalculadoraPartidasRankeadas {

    // Funcao que calcula o saldo de vitorias (vitorias - derrotas)
    public static int calcularSaldo(int vitorias, int derrotas) {
        return vitorias - derrotas;
    }

    // Funcao que retorna o nivel do jogador com base na quantidade de vitorias
    public static String calcularNivel(int vitorias) {
        if (vitorias < 10) {
            return "Ferro";
        } else if (vitorias <= 20) {
            return "Bronze";
        } else if (vitorias <= 50) {
            return "Prata";
        } else if (vitorias <= 80) {
            return "Ouro";
        } else if (vitorias <= 90) {
            return "Diamante";
        } else if (vitorias <= 100) {
            return "Lendario";
        } else {
            return "Imortal";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar;

        do {
            System.out.print("Informe a quantidade de vitorias: ");
            int vitorias = scanner.nextInt();

            System.out.print("Informe a quantidade de derrotas: ");
            int derrotas = scanner.nextInt();

            int saldoVitorias = calcularSaldo(vitorias, derrotas);
            String nivel = calcularNivel(vitorias);

            System.out.println("O Heroi tem de saldo de " + saldoVitorias + " esta no nivel de " + nivel);

            System.out.print("Deseja calcular outro jogador? (s/n): ");
            continuar = scanner.next();
            scanner.nextLine();
        } while (continuar.equalsIgnoreCase("s"));

        scanner.close();
    }
}
