package monitoramento;

public class DadosMissao {
    private double latitude;
    private double longitude;
    private double combustivel;
    private int tripulantes;
    private String trajetoria;
    private static final String SENHA = "NASA2026";

    public DadosMissao() {
        this.latitude = 0;
        this.longitude = 0;
        this.combustivel = 100;
        this.tripulantes = 3;
        this.trajetoria = "Órbita Terrestre";
    }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public double getCombustivel() { return combustivel; }
    public int getTripulantes() { return tripulantes; }
    public String getTrajetoria() { return trajetoria; }

    public void setCoordenadas(double lat, double lon, String senha) {
        if (senha.equals(SENHA)) {
            this.latitude = lat;
            this.longitude = lon;
            System.out.println("Coordenadas atualizadas!");
        } else {
            System.out.println("Senha incorreta!");
        }
    }

    public void setCombustivel(double combustivel) {
        if (combustivel < 0) {
            System.out.println("Erro: Combustível não pode ser negativo!");
        } else if (combustivel > 100) {
            System.out.println("Ajustando para 100%");
            this.combustivel = 100;
        } else {
            this.combustivel = combustivel;
        }
        
        if (this.combustivel < 20) {
            System.out.println("ALERTA: Combustível abaixo de 20%!");
        }
    }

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

    public void exibirDados() {
        System.out.println("Coordenadas: " + latitude + ", " + longitude);
        System.out.println("Combustível: " + combustivel + "%");
        System.out.println("Tripulantes: " + tripulantes);
        System.out.println("Trajetória: " + trajetoria);
    }
}