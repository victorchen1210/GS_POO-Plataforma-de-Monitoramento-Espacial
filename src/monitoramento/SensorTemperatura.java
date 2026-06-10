package monitoramento;
import java.util.Random;

public class SensorTemperatura implements Sensor {
    private double limiteMin = -50;
    private double limiteMax = 100;
    private Random random = new Random();

    @Override
    public double lerValor() {
        return -60 + random.nextDouble() * 180;
    }

    @Override
    public boolean verificarFuncionamento() {
        return random.nextDouble() > 0.1;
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
        return valor < limiteMin || valor > limiteMax;
    }
}