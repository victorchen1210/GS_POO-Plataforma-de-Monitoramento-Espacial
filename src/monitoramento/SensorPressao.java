package monitoramento;
import java.util.Random;

// Sensor de pressão - implementa a interface Sensor
public class SensorPressao implements Sensor {
    private double limiteMin = 80;
    private double limiteMax = 120;
    private Random random = new Random();

    @Override
    public double lerValor() {
        return 50 + random.nextDouble() * 150; // Valor aleatório entre 50 e 200
    }

    @Override
    public boolean verificarFuncionamento() {
        return random.nextDouble() > 0.1;
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Pressão";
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