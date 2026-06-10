package monitoramento;

public class PropulsaoEletrica extends SistemaPropulsao {
    public PropulsaoEletrica() {
        super("Propulsão Elétrica");
    }

    @Override
    public double calcularEmpuxo() {
        if (!ligado) return 0;
        return potencia * 80;
    }

    @Override
    public void acelerar() {
        if (!ligado) {
            System.out.println("Motor desligado!");
            return;
        }
        System.out.println("⚡ " + nome + " acelerando!");
        System.out.println("   Empuxo: " + calcularEmpuxo() + " kN");
    }
}