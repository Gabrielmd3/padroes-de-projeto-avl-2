package questao_3;

public class EstadoAlertaAmarelo extends AbstractUsinaState {
    @Override
    public String getStatusName() { return "ALERTA_AMARELO"; }

    @Override
    public void onTemperaturaChange(Usina usina, double novaTemperatura) {
        // REGRA: ALERTA_AMARELO → ALERTA_VERMELHO
        if (novaTemperatura > 400) {
            System.out.println("PERIGO: Temperatura > 400°C!");
            
            /*
             * JUSTIFICATIVA (Design): A regra "por mais de 30s"
             * seria implementada AQUI. Esta classe de estado
             * iniciaria um Timer/Thread. Se a temperatura caísse
             * (próximo 'if'), o timer seria cancelado. Se o timer
             * "disparasse", a transição ocorreria.
             * Para este exercício, faremos a transição imediata.
             */
            usina.setState(new EstadoAlertaVermelho());
        }
        // REGRA (Bidirecional): Retorno ao normal
        else if (novaTemperatura <= 300) {
            System.out.println("INFO: Temperatura normalizada.");
            usina.setState(new EstadoOperacaoNormal());
        }
    }
    
    // (Não pode desligar direto de Amarelo, por exemplo)
}
