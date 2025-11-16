package questao_3;

public class EstadoEmergencia extends AbstractUsinaState {
    @Override
    public String getStatusName() { return "EMERGENCIA (LOCKDOWN)"; }

    /*
     * JUSTIFICATIVA (Regra): Este é um estado terminal.
     * Ele ignora TODOS os eventos de temperatura e falhas
     * (pois já está em emergência).
     * Ele também não pode entrar em manutenção.
     * A única saída seria um desligamento manual.
     */
     
    @Override
    public void requestMaintenance(Usina usina, UsinaState previousState) {
        System.out.println("ERRO: Impossível entrar em manutenção durante EMERGENCIA.");
    }

    @Override
    public void requestShutdown(Usina usina) {
        System.out.println("ACIONANDO DESLIGAMENTO DE EMERGENCIA...");
        usina.setState(new EstadoDesligada());
    }
}
