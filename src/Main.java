import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        Lutador[] lutadores = new Lutador[2];

        // Leitura dos lutadores (nome e tipo)
        for (int i = 0; i < lutadores.length; i++) {
            String nome;
            // Leitura do nome
            nome = lerStringSegura(sc, "Digite o nome do lutador " + (i + 1) + ":");

            String tipo = "";
            do {
                tipo = lerStringSegura(sc, "Escolha o tipo (leve, medio, pesado):").trim().toLowerCase();
                if (!tipo.equals("leve") && !tipo.equals("medio") && !tipo.equals("pesado")) {
                    System.out.println("Tipo inválido! Digite 'leve', 'medio' ou 'pesado'.");
                } else {
                    break;
                }
            } while (true);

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
            }
        }

        Lutador jogador = lutadores[0];
        Lutador oponente = lutadores[1];

        System.out.println("\n===== STATUS INICIAL =====");
        jogador.mostrarStatus();
        oponente.mostrarStatus();

        // Loop principal do combate
        while (jogador.estaVivo() && oponente.estaVivo()) {

            // Lê a escolha do jogador
            int escolha = lerIntSeguro(sc,
                    "\nEscolha sua ação:\n1 - Ataque normal\n2 - Ataque especial\n3 - Defesa\nDigite o número da ação:",
                    1, 3);

            // Executa ação do jogador (já validada)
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

            // verifica se o oponente morreu após a ação do jogador
            if (!oponente.estaVivo()) break;

            // Ação do oponente
            int acaoOponente = random.nextInt(3) + 1;
            System.out.println("\nAção do oponente:");
            if (acaoOponente == 1)
                oponente.atacar(jogador);
            else if (acaoOponente == 2)
                oponente.especial(jogador);
            else
                oponente.defender();

            // Mostra status após as duas ações
            jogador.mostrarStatus();
            oponente.mostrarStatus();
        }

        if (jogador.estaVivo()) {
            System.out.println("\n===== VOCÊ VENCEU! =====");
        } else {
            System.out.println("\n===== O OPONENTE VENCEU! =====");
        }

        try {
            sc.close();
        } catch (Exception e) {
        }
    }

    private static String lerStringSegura(Scanner sc, String prompt) {
        String entrada = "";
        while (true) {
            try {
                System.out.println(prompt);
                entrada = sc.nextLine();
                if (entrada == null) {
                    System.out.println("Entrada inválida. Tente novamente.");
                    continue;
                }
                entrada = entrada.trim();
                if (entrada.isEmpty()) {
                    System.out.println("Entrada vazia. Por favor, digite algo válido.");
                    continue;
                }
                return entrada;
            } catch (Exception e) {

                System.out.println("Erro ao ler entrada. Tente novamente.");
                try {
                    sc.nextLine();
                } catch (Exception ignored) {
                }
            }
        }





    }
}