package monitoramento;

public abstract class SistemaPropulsao {
    protected String nome;
    protected boolean ligado;
    protected int potencia;

    public SistemaPropulsao(String nome) {
        this.nome = nome;
        this.ligado = false;
        this.potencia = 0;
    }

    public void ligar() {
        ligado = true;
        System.out.println(nome + " ligado.");
    }

    public void desligar() {
        ligado = false;
        potencia = 0;
        System.out.println(nome + " desligado.");
    }

    public void setPotencia(int potencia) {
        if (potencia >= 0 && potencia <= 100) {
            this.potencia = potencia;
            System.out.println("Potência: " + potencia + "%");
        } else {
            System.out.println("Potência deve ser entre 0 e 100");
        }
    }

    public abstract double calcularEmpuxo();
    public abstract void acelerar();
}