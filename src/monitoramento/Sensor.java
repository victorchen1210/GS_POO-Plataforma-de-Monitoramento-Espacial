package monitoramento;

// Interface - contrato que todo sensor deve seguir
public interface Sensor {
    double lerValor();              // Pega a leitura do sensor
    boolean verificarFuncionamento(); // Verifica se está funcionando
    String retornarTipo();          // Diz qual tipo de sensor é
    void definirLimite(double minimo, double maximo); // Define limites de alerta
    boolean verificarAlerta();      // Verifica se passou do limite
}