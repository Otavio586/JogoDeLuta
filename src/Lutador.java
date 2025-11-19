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

    // Métodos abstratos que as subclasses implementarão
    public abstract void atacar(Lutador oponente);

    public abstract void especial(Lutador oponente);

    public abstract void defender();

    // Método utilitário para aplicar dano com garantia de não ficar abaixo de 0
    public void receberDano(int dano) {
        if (dano < 0) dano = 0;
        this.vida -= dano;
        if (this.vida < 0) this.vida = 0;
    }

    // Método utilitário para gastar energia (retorna true se conseguiu gastar)
    public boolean gastarEnergia(int custo) {
        if (this.energia >= custo) {
            this.energia -= custo;
            return true;
        } else {
            return false;
        }
    }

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