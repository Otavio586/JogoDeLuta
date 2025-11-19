public class LutadorLeve extends Lutador {

    private static final int CUSTO_ESPECIAL = 20;

    public LutadorLeve(String nome) {
        super(nome, 80, 100, 10);
    }

    @Override
    public void atacar(Lutador oponente) {
        // Consistência de combate: ambos devem estar vivos
        if (!this.estaVivo()) {
            System.out.println(this.nome + " está fora de combate e não pode atacar.");
            return;
        }
        if (oponente == null || !oponente.estaVivo()) {
            System.out.println("Alvo inválido ou já nocauteado. Ataque não realizado.");
            return;
        }

        System.out.println(nome + " atacou rapidamente!");
        oponente.receberDano(forca);
    }

    @Override
    public void especial(Lutador oponente) {
        if (!this.estaVivo()) {
            System.out.println(this.nome + " está fora de combate e não pode usar especial.");
            return;
        }
        if (oponente == null || !oponente.estaVivo()) {
            System.out.println("Alvo inválido ou já nocauteado. Especial não realizado.");
            return;
        }

        // Validação de energia antes de executar o especial
        if (gastarEnergia(CUSTO_ESPECIAL)) {
            System.out.println(nome + " usou Golpe Ágil!");
            oponente.receberDano(forca + 10);
        } else {
            System.out.println("Energia insuficiente para o especial!");
        }
    }

    @Override
    public void defender() {
        if (!this.estaVivo()) {
            System.out.println(this.nome + " está fora de combate e não pode defender.");
            return;
        }
        System.out.println(nome + " esquivou e recuperou energia!");
        energia += 10;
    }
}