package monitoramento;
import java.util.Random;

public class SensorRadiacao implements Sensor {
    private double limiteMin = 0;
    private double limiteMax = 5;
    private Random random = new Random();

    @Override
    public double lerValor() {
        return random.nextDouble() * 10;
    }

    @Override
    public boolean verificarFuncionamento() {
        return random.nextDouble() > 0.15;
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