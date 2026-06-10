package monitoramento;

public class PropulsaoQuimica extends SistemaPropulsao {
    public PropulsaoQuimica() {
        super("Propulsão Química");
    }

    @Override
    public double calcularEmpuxo() {
        if (!ligado) return 0;
        return potencia * 150;
    }

    @Override
    public void acelerar() {
        if (!ligado) {
            System.out.println("Motor desligado!");
            return;
        }
        System.out.println(nome + " acelerando!");
        System.out.println("   Empuxo: " + calcularEmpuxo() + " kN");
    }
}