public class LutadorLeve extends Lutador {

    public LutadorLeve(String nome) {
        super(nome, 80, 100, 10);
    }

    @Override
    public void atacar(Lutador oponente) {
        System.out.println(nome + " atacou rapidamente!");
        oponente.vida -= forca;
    }

    @Override
    public void especial(Lutador oponente) {
        if (energia >= 20) {
            System.out.println(nome + " usou Golpe Ágil!");
            oponente.vida -= (forca + 10);
            energia -= 20;
        } else {
            System.out.println("Energia insuficiente para o especial!");
        }
    }

    @Override
    public void defender() {
        System.out.println(nome + " esquivou e recuperou energia!");
        energia += 10;
    }
}
