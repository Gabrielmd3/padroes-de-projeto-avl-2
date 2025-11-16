package questao_3;

public class EstadoManutencao extends AbstractUsinaState {
    
    // Armazena o estado anterior para poder retornar
    private final UsinaState previousState;

    public EstadoManutencao(UsinaState previousState) {
        this.previousState = previousState;
    }
    
    @Override
    public String getStatusName() { return "MANUTENCAO"; }

    /*
     * JUSTIFICATIVA (Regra "Sobrescrever"):
     * Como estamos em manutenção, ignoramos todos os eventos
     * de sensores. Não sobrescrevemos onTemperaturaChange
     * nem onFalhaSistemaResfriamento, então eles usam
     * a implementação vazia da classe Abstrata.
     */

    @Override
    public void exitMaintenance(Usina usina) {
        System.out.println("Saindo da manutenção. Retornando ao estado: " + previousState.getStatusName());
        usina.setState(this.previousState);
    }
    
    @Override
    public void requestMaintenance(Usina usina, UsinaState previousState) {
        System.out.println("INFO: Já está em manutenção.");
    }
}
