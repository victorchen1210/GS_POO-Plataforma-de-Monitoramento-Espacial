package monitoramento;

// Propulsão Química - herda de SistemaPropulsao
public class PropulsaoQuimica extends SistemaPropulsao {
    
    public PropulsaoQuimica() {
        super("Propulsão Química"); // Chama o construtor da mãe
    }

    @Override
    public double calcularEmpuxo() {
        if (!ligado) return 0;
        return potencia * 150; // Empuxo: 150 kN por % de potência
    }

    @Override
    public void acelerar() {
        if (!ligado) {
            System.out.println("❌ Motor desligado!");
            return;
        }
        System.out.println("🔥 " + nome + " acelerando!");
        System.out.println("   Empuxo: " + calcularEmpuxo() + " kN");
    }
}