package monitoramento;

// Classe abstrata - molde para todos os componentes da nave
public abstract class ComponenteEspacial {
    protected String id;
    protected String nome;
    protected String status;
    protected double temperatura;

    // Construtor
    public ComponenteEspacial(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.status = "Desligado";
        this.temperatura = 20.0;
    }

    // Liga o componente
    public void ligar() {
        status = "Ligado";
        System.out.println(nome + " foi ligado.");
    }

    // Desliga o componente
    public void desligar() {
        status = "Desligado";
        System.out.println(nome + " foi desligado.");
    }

    // Método abstrato - cada filha implementa do seu jeito
    public abstract void verificarStatus();
}