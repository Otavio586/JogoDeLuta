public abstract class Lutador {

    protected String nome;
    protected int vida;
    protected int energia;
    protected int forca;

    public Lutador(String nome, int vida, int energia, int forca) {
        this.nome = nome;
        this.vida = vida;
        this.energia = energia;
        this.forca = forca;
    }

    public abstract void atacar(Lutador oponente);

    public abstract void especial(Lutador oponente);

    public abstract void defender();

    public void mostrarStatus() {
        System.out.println("====== STATUS DO LUTADOR ======");
        System.out.println("Nome: " + nome);
        System.out.println("Vida: " + vida);
        System.out.println("Energia: " + energia);
        System.out.println("===============================");
    }

    public boolean estaVivo() {
        return vida > 0;
    }
}