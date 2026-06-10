package monitoramento;

// Propulsão Elétrica - herda de SistemaPropulsao
public class PropulsaoEletrica extends SistemaPropulsao {
    
    public PropulsaoEletrica() {
        super("Propulsão Elétrica"); // Chama o construtor da mãe
    }

    @Override
    public double calcularEmpuxo() {
        if (!ligado) return 0;
        return potencia * 80; // Empuxo: 80 kN por % de potência
    }

    @Override
    public void acelerar() {
        if (!ligado) {
            System.out.println("❌ Motor desligado!");
            return;
        }
        System.out.println(nome + " acelerando!");
        System.out.println("   Empuxo: " + calcularEmpuxo() + " kN");
    }
}