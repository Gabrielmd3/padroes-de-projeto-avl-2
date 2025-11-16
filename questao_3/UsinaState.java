package questao_3;

/**
 * [PADRÃO STATE] - A Interface de Estado (State).
 *
 * JUSTIFICATIVA: Define o "contrato" de todos os comportamentos
 * possíveis que podem ocorrer na usina. Cada estado concreto
 * implementará esta interface para definir o comportamento
 * específico DAQUELE estado.
 *
 * JUSTIFICATIVA (SOLID - Liskov): A Usina (Contexto) irá
 * programar para esta interface, permitindo a substituição
 * de estados em tempo de execução.
 */
public interface UsinaState {

    // Eventos que podem causar transições
    void onTemperaturaChange(Usina usina, double novaTemperatura);
    void onFalhaSistemaResfriamento(Usina usina);
    
    // Ações do operador
    void requestStartup(Usina usina);
    void requestShutdown(Usina usina);
    
    /**
     * JUSTIFICATIVA (Requisito "Manutenção"):
     * Define como o estado lida com a entrada em manutenção.
     * Note que passamos o 'previousState' para que o novo
     * estado de manutenção saiba para onde voltar.
     */
    void requestMaintenance(Usina usina, UsinaState previousState);
    void exitMaintenance(Usina usina);

    String getStatusName();
}
