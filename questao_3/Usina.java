package questao_3;

/**
 * [PADRÃO STATE] - O Contexto.
 *
 * JUSTIFICATIVA: Esta classe gerencia os dados (sensores) e
 * mantém uma referência ao seu ESTADO ATUAL.
 *
 * JUSTIFICATIVA (SOLID - SRP): A responsabilidade da Usina
 * é manter os dados e delegar. A lógica de negócio está
 * nos objetos de Estado.
 *
 * JUSTIFICATIVA (SOLID - OCP): Esta classe NUNCA MUDA.
 * Para adicionar novos estados, não tocamos neste código.
 */
public class Usina {

    private UsinaState currentState;
    // Dados dos sensores (o "contexto complexo")
    private double temperatura;
    private double pressao;
    private boolean sistemaResfriamentoOK = true;

    public Usina() {
        // Estado inicial
        this.currentState = new EstadoDesligada();
        this.temperatura = 25.0;
        this.pressao = 1.0;
    }

    // O método central para transição de estado.
    // Usado pelos próprios objetos de estado.
    public void setState(UsinaState newState) {
        System.out.println(
            "[TRANSICAO] Mudando de " + this.currentState.getStatusName() +
            " para " + newState.getStatusName()
        );
        this.currentState = newState;
    }

    // --- Métodos de Evento (Delegam para o Estado) ---

    public void atualizarTemperatura(double novaTemperatura) {
        this.temperatura = novaTemperatura;
        // Delega a lógica para o estado atual
        this.currentState.onTemperaturaChange(this, novaTemperatura);
    }
    
    public void reportarFalhaResfriamento() {
        this.sistemaResfriamentoOK = false;
        // Delega a lógica
        this.currentState.onFalhaSistemaResfriamento(this);
    }
    
    public void tentarLigar() {
        this.currentState.requestStartup(this);
    }
    
    public void tentarDesligar() {
        this.currentState.requestShutdown(this);
    }
    
    public void entrarEmManutencao() {
        // Passa o estado atual para o novo estado de manutenção
        this.currentState.requestMaintenance(this, this.currentState);
    }
    
    public void sairDaManutencao() {
        this.currentState.exitMaintenance(this);
    }

    // Getters para os estados usarem
    public double getTemperatura() { return temperatura; }
    public boolean isSistemaResfriamentoOK() { return sistemaResfriamentoOK; }
    public void setSistemaResfriamentoOK(boolean status) { this.sistemaResfriamentoOK = status; }
    public String getStatus() { return this.currentState.getStatusName(); }
}
