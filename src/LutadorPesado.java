public class LutadorPesado extends Lutador {

    public LutadorPesado(String nome) {
        super(nome, 140, 100, 25);
    }

    @Override
    public void atacar(Lutador oponente) {
        System.out.println(nome + " deu um ataque pesado!");
        oponente.vida -= forca;
    }

    @Override
    public void especial(Lutador oponente) {
        if (energia >= 40) {
            System.out.println(nome + " usou Golpe Brutal!");
            oponente.vida -= (forca + 30);
            energia -= 40;
        } else {
            System.out.println("Energia insuficiente para o especial!");
        }
    }

    @Override
    public void defender() {
        System.out.println(nome + " absorveu parte do dano e recuperou energia!");
        energia += 20;
    }
}