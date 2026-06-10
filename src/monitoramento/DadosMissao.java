package monitoramento;

// Classe com encapsulamento - dados protegidos
public class DadosMissao {
    private double latitude;
    private double longitude;
    private double combustivel;
    private int tripulantes;
    private String trajetoria;
    private static final String SENHA = "NASA2026"; // Senha para dados sensíveis

    // Construtor - valores iniciais
    public DadosMissao() {
        this.latitude = 0;
        this.longitude = 0;
        this.combustivel = 100;
        this.tripulantes = 3;
        this.trajetoria = "Órbita Terrestre";
    }

    // Getters - todos podem ler
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public double getCombustivel() { return combustivel; }
    public int getTripulantes() { return tripulantes; }
    public String getTrajetoria() { return trajetoria; }

    // Só pode alterar coordenadas com senha
    public void setCoordenadas(double lat, double lon, String senha) {
        if (senha.equals(SENHA)) {
            this.latitude = lat;
            this.longitude = lon;
            System.out.println("✅ Coordenadas atualizadas!");
        } else {
            System.out.println("❌ Senha incorreta!");
        }
    }

    // Validação: combustível não pode ser negativo nem > 100
    public void setCombustivel(double combustivel) {
        if (combustivel < 0) {
            System.out.println("Erro: Combustível não pode ser negativo!");
        } else if (combustivel > 100) {
            System.out.println("Ajustando para 100%");
            this.combustivel = 100;
        } else {
            this.combustivel = combustivel;
        }
        
        // Alerta se combustível baixo
        if (this.combustivel < 20) {
            System.out.println("ALERTA: Combustível abaixo de 20%!");
        }
    }

    // Só pode alterar tripulantes com senha
    public void setTripulantes(int tripulantes, String senha) {
        if (senha.equals(SENHA)) {
            if (tripulantes > 0) {
                this.tripulantes = tripulantes;
            }
        }
    }

    public void setTrajetoria(String trajetoria) {
        this.trajetoria = trajetoria;
    }

    // Mostra todos os dados
    public void exibirDados() {
        System.out.println("Coordenadas: " + latitude + ", " + longitude);
        System.out.println("Combustível: " + combustivel + "%");
        System.out.println("Tripulantes: " + tripulantes);
        System.out.println("Trajetória: " + trajetoria);
    }
}