package monitoramento;

public interface Sensor {
    double lerValor();
    boolean verificarFuncionamento();
    String retornarTipo();
    void definirLimite(double minimo, double maximo);
    boolean verificarAlerta();
}