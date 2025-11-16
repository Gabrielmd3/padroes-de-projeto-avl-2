package questao_3;

public class EstadoAlertaVermelho extends AbstractUsinaState {
    @Override
    public String getStatusName() { return "ALERTA_VERMELHO"; }

    @Override
    public void onFalhaSistemaResfriamento(Usina usina) {
        // REGRA: ALERTA_VERMELHO → EMERGENCIA
        System.out.println("CATASTROFE: Resfriamento falhou em ALERTA VERMELHO!");
        usina.setState(new EstadoEmergencia());
    }

    @Override
    public void onTemperaturaChange(Usina usina, double novaTemperatura) {
        // REGRA (Bidirecional): Retorno ao amarelo
        if (novaTemperatura <= 350) { // Histerese
            System.out.println("INFO: Temperatura reduzida para nível Amarelo.");
            usina.setState(new EstadoAlertaAmarelo());
        }
    }
    
    /*
     * JUSTIFICATIVA (Regra): Note que onFalhaSistemaResfriamento()
     * em EstadoOperacaoNormal não faz nada. A emergência SÓ PODE
     * ser ativada por esta regra, vinda do ALERTA_VERMELHO,
     * conforme solicitado.
     */
}