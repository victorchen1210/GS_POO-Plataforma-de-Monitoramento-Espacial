package monitoramento;

public abstract class ComponenteEspacial {
    protected String id;
    protected String nome;
    protected String status;
    protected double temperatura;

    public ComponenteEspacial(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.status = "Desligado";
        this.temperatura = 20.0;
    }

    public void ligar() {
        status = "Ligado";
        System.out.println(nome + " foi ligado.");
    }

    public void desligar() {
        status = "Desligado";
        System.out.println(nome + " foi desligado.");
    }

    public abstract void verificarStatus();
}