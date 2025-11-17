import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        Lutador[] lutadores = new Lutador[2];

        for (int i = 0; i < lutadores.length; i++) {
            System.out.println("Digite o nome do lutador " + (i + 1) + ":");
            String nome = sc.nextLine();

            System.out.println("Escolha o tipo (leve, medio, pesado):");
            String tipo = sc.nextLine().toLowerCase();

            switch (tipo) {
                case "leve":
                    lutadores[i] = new LutadorLeve(nome);
                    break;
                case "medio":
                    lutadores[i] = new LutadorMedio(nome);
                    break;
                case "pesado":
                    lutadores[i] = new LutadorPesado(nome);
                    break;
                default:
                    System.out.println("Tipo inválido! Atribuindo lutador médio.");
                    lutadores[i] = new LutadorMedio(nome);
            }
        }

        Lutador jogador = lutadores[0];
        Lutador oponente = lutadores[1];

        System.out.println("\n===== STATUS INICIAL =====");
        jogador.mostrarStatus();
        oponente.mostrarStatus();

        while (jogador.estaVivo() && oponente.estaVivo()) {

            System.out.println("\nEscolha sua ação:");
            System.out.println("1 - Ataque normal");
            System.out.println("2 - Ataque especial");
            System.out.println("3 - Defesa");

            int escolha = sc.nextInt();

            switch (escolha) {
                case 1:
                    jogador.atacar(oponente);
                    break;
                case 2:
                    jogador.especial(oponente);
                    break;
                case 3:
                    jogador.defender();
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

            if (!oponente.estaVivo()) break;

            int acaoOponente = random.nextInt(3) + 1;

            System.out.println("\nAção do oponente:");
            if (acaoOponente == 1)
                oponente.atacar(jogador);
            else if (acaoOponente == 2)
                oponente.especial(jogador);
            else
                oponente.defender();

            jogador.mostrarStatus();
            oponente.mostrarStatus();
        }

        if (jogador.estaVivo()) {
            System.out.println("\n===== VOCÊ VENCEU! =====");
        } else {
            System.out.println("\n===== O OPONENTE VENCEU! =====");
        }

        sc.close();
    }
}