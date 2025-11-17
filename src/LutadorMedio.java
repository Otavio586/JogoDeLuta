public class LutadorMedio extends Lutador {

    public LutadorMedio(String nome) {
        super(nome, 100, 100, 15);
    }

    @Override
    public void atacar(Lutador oponente) {
        System.out.println(nome + " deu um ataque equilibrado!");
        oponente.vida -= forca;
    }

    @Override
    public void especial(Lutador oponente) {
        if (energia >= 30) {
            System.out.println(nome + " usou Golpe Firme!");
            oponente.vida -= (forca + 20);
            energia -= 30;
        } else {
            System.out.println("Energia insuficiente para o especial!");
        }
    }

    @Override
    public void defender() {
        System.out.println(nome + " bloqueou o ataque e ganhou energia!");
        energia += 15;
    }
}