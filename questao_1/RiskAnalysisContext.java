package questao_1;
/**
 * [PADRÃO STRATEGY] - O Contexto.
 *
 * JUSTIFICATIVA:
 * Esta classe gerencia o estado (FinancialContextData) e a estratégia
 * atual (RiskAlgorithmStrategy).
 *
 * JUSTIFICATIVA (SOLID - Dependency Inversion):
 * O Contexto depende da ABSTRAÇÃO (RiskAlgorithmStrategy),
 * e não de nenhuma implementação concreta (ValueAtRiskStrategy, etc.).
 * Isso desacopla o código.
 *
 * O cliente (ex: Main) usará esta classe para realizar a análise.
 */
public class RiskAnalysisContext {

    private RiskAlgorithmStrategy currentStrategy;
    private final FinancialContextData contextData;

    public RiskAnalysisContext(FinancialContextData contextData) {
        this.contextData = contextData;
        // Pode-se definir uma estratégia padrão se desejado,
        // mas vamos deixar explícito para o cliente definir.
    }

    /**
     * JUSTIFICATIVA: Este é o método chave que permite a
     * TROCA DINÂMICA (em tempo de execução) do algoritmo,
     * conforme exigido pelo problema.
     *
     * @param strategy A nova estratégia a ser usada.
     */
    public void setStrategy(RiskAlgorithmStrategy strategy) {
        System.out.println("\n[SISTEMA] Trocando estratégia de análise para: " + strategy.getClass().getSimpleName());
        this.currentStrategy = strategy;
    }

    /**
     * O cliente chama este método. O cliente não sabe (e não se importa)
     * qual algoritmo está sendo executado. Ele apenas delega a execução
     * para o objeto de estratégia atual.
     *
     * @return O resultado do cálculo.
     */
    public RiskResult performAnalysis() {
        if (this.currentStrategy == null) {
            throw new IllegalStateException("Nenhum algoritmo de estratégia foi definido antes da análise.");
        }
        
        // Delega a chamada para o objeto Strategy injetado
        return this.currentStrategy.calculateRisk(this.contextData);
    }
}