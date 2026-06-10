package monitoramento;
import java.util.Scanner;
import java.util.Random;

// Classe principal - com o menu interativo
public class SistemaMonitoramento {
    private static Scanner scanner = new Scanner(System.in);
    
    // Criando todos os objetos do sistema
    private static SensorTemperatura temp = new SensorTemperatura();
    private static SensorPressao press = new SensorPressao();
    private static SensorRadiacao rad = new SensorRadiacao();
    private static PropulsaoQuimica pq = new PropulsaoQuimica();
    private static PropulsaoEletrica pe = new PropulsaoEletrica();
    private static DadosMissao dados = new DadosMissao();

    public static void main(String[] args) {
        int opcao;
        do {
            // Menu principal
            System.out.println("\n=== MONITORAMENTO ESPACIAL ===");
            System.out.println("1 - Sensores");
            System.out.println("2 - Propulsão");
            System.out.println("3 - Dados da Missão");
            System.out.println("4 - Alertas");
            System.out.println("5 - Status");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            
            switch(opcao) {
                case 1: verSensores(); break;
                case 2: menuPropulsao(); break;
                case 3: menuDados(); break;
                case 4: alertas(); break;
                case 5: status(); break;
                case 0: System.out.println("Saindo..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while(opcao != 0);
    }
    
    // Opção 1: Mostra leitura dos sensores
    private static void verSensores() {
        System.out.println("\n--- SENSORES ---");
        System.out.printf("Temperatura: %.2f °C\n", temp.lerValor());
        System.out.printf("Pressão: %.2f kPa\n", press.lerValor());
        System.out.printf("Radiação: %.2f mSv\n", rad.lerValor());
    }
    
    // Opção 2: Controle da propulsão
    private static void menuPropulsao() {
        System.out.println("\n1 - Química | 2 - Elétrica");
        int tipo = scanner.nextInt();
        SistemaPropulsao p = (tipo == 1) ? pq : pe;
        
        System.out.println("1-Ligar 2-Desligar 3-Acelerar 4-Potência");
        int acao = scanner.nextInt();
        
        switch(acao) {
            case 1: p.ligar(); break;
            case 2: p.desligar(); break;
            case 3: p.acelerar(); break;
            case 4: 
                System.out.print("Potência (0-100): ");
                p.setPotencia(scanner.nextInt());
                break;
        }
    }
    
    // Opção 3: Abastecer
    private static void menuDados() {
        System.out.println("\n--- DADOS ---");
        dados.exibirDados();
        System.out.print("Abastecer (litros): ");
        double qtd = scanner.nextDouble();
        dados.setCombustivel(dados.getCombustivel() + qtd);
    }
    
    // Opção 4: Verifica alertas
    private static void alertas() {
        System.out.println("\n--- ALERTAS ---");
        double t = temp.lerValor();
        double p = press.lerValor();
        double r = rad.lerValor();
        
        if(t < -50 || t > 100) System.out.println("🚨 TEMPERATURA CRÍTICA!");
        if(p < 80 || p > 120) System.out.println("🚨 PRESSÃO CRÍTICA!");
        if(r > 5) System.out.println("🚨 RADIAÇÃO CRÍTICA!");
        if(dados.getCombustivel() < 20) System.out.println("🚨 COMBUSTÍVEL BAIXO!");
    }
    
    // Opção 5: Mostra tudo
    private static void status() {
        System.out.println("\n=== STATUS COMPLETO ===");
        verSensores();
        System.out.println("\nQuímica: " + (pq.ligado ? "Ligado" : "Desligado"));
        System.out.println("Elétrica: " + (pe.ligado ? "Ligado" : "Desligado"));
        dados.exibirDados();
    }
}