package monitoramento;
import java.util.Random;

// Sensor de radiação - implementa a interface Sensor
public class SensorRadiacao implements Sensor {
    private double limiteMin = 0;
    private double limiteMax = 5;
    private Random random = new Random();

    @Override
    public double lerValor() {
        return random.nextDouble() * 10; // Valor aleatório entre 0 e 10
    }

    @Override
    public boolean verificarFuncionamento() {
        return random.nextDouble() > 0.15; // 85% de chance de estar ok
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Radiação";
    }

    @Override
    public void definirLimite(double minimo, double maximo) {
        this.limiteMin = minimo;
        this.limiteMax = maximo;
    }

    @Override
    public boolean verificarAlerta() {
        double valor = lerValor();
        return valor < limiteMin || valor > limiteMax;
    }
}