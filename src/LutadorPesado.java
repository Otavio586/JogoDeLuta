public class LutadorPesado extends Lutador {

    private static final int CUSTO_ESPECIAL = 40;

    public LutadorPesado(String nome) {
        super(nome, 140, 100, 25);
    }

    @Override
    public void atacar(Lutador oponente) {
        if (!this.estaVivo()) {
            System.out.println(this.nome + " está fora de combate e não pode atacar.");
            return;
        }
        if (oponente == null || !oponente.estaVivo()) {
            System.out.println("Alvo inválido ou já nocauteado. Ataque não realizado.");
            return;
        }

        System.out.println(nome + " deu um ataque pesado!");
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

        if (gastarEnergia(CUSTO_ESPECIAL)) {
            System.out.println(nome + " usou Golpe Brutal!");
            oponente.receberDano(forca + 30);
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
        System.out.println(nome + " absorveu parte do dano e recuperou energia!");
        energia += 20;
    }
}