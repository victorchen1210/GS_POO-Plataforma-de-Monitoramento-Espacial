package monitoramento;
import java.util.Random;

// Sensor de temperatura - implementa a interface Sensor
public class SensorTemperatura implements Sensor {
    private double limiteMin = -50;
    private double limiteMax = 100;
    private Random random = new Random();

    @Override
    public double lerValor() {
        return -60 + random.nextDouble() * 180; // Valor aleatório entre -60 e 120
    }

    @Override
    public boolean verificarFuncionamento() {
        return random.nextDouble() > 0.1; // 90% de chance de estar ok
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Temperatura";
    }

    @Override
    public void definirLimite(double minimo, double maximo) {
        this.limiteMin = minimo;
        this.limiteMax = maximo;
    }

    @Override
    public boolean verificarAlerta() {
        double valor = lerValor();
        return valor < limiteMin || valor > limiteMax; // Alerta se fora do limite
    }
}