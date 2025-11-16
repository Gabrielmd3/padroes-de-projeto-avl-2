package questao_3;

/**
 * JUSTIFICATIVA (Design): Classe 'Convenience'.
 * Fornece implementações padrão (vazias) para todos os métodos.
 * As classes de estado concretas só precisam sobrescrever
 * os eventos que são relevantes para elas.
 * Isso torna o código do estado mais limpo.
 */
public abstract class AbstractUsinaState implements UsinaState {
    
    // Implementações padrão (não fazem nada)
    @Override
    public void onTemperaturaChange(Usina usina, double novaTemperatura) {}
    
    @Override
    public void onFalhaSistemaResfriamento(Usina usina) {}
    
    @Override
    public void requestStartup(Usina usina) {
        System.out.println("Ação 'Ligar' ignorada no estado " + getStatusName());
    }
    
    @Override
    public void requestShutdown(Usina usina) {
        System.out.println("Ação 'Desligar' ignorada no estado " + getStatusName());
    }
    
    @Override
    public void requestMaintenance(Usina usina, UsinaState previousState) {
        System.out.println("Entrando em manutenção...");
        usina.setState(new EstadoManutencao(previousState));
    }
    
    @Override
    public void exitMaintenance(Usina usina) {
        System.out.println("Ação 'Sair da Manutenção' ignorada no estado " + getStatusName());
    }
}