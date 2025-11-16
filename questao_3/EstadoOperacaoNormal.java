package questao_3;

public class EstadoOperacaoNormal extends AbstractUsinaState {
    @Override
    public String getStatusName() { return "OPERACAO_NORMAL"; }

    @Override
    public void onTemperaturaChange(Usina usina, double novaTemperatura) {
        // REGRA: OPERACAO_NORMAL → ALERTA_AMARELO
        if (novaTemperatura > 300) {
            System.out.println("ALERTA: Temperatura > 300°C!");
            usina.setState(new EstadoAlertaAmarelo());
        }
    }
    
    @Override
    public void requestShutdown(Usina usina) {
        System.out.println("Iniciando procedimento de desligamento...");
        usina.setState(new EstadoDesligada());
    }
}