package questao_1;
/**
 * [PADRÃO STRATEGY] - A Interface da Estratégia.
 *
 * JUSTIFICATIVA (SOLID):
 * - Define um "contrato" comum para uma família de algoritmos (VaR, ES, etc.).
 * - Permite que o Contexto (RiskAnalysisContext) trate todos os algoritmos
 * de forma uniforme (Princípio de Liskov).
 * - Permite que o sistema seja Aberto para Extensão (podemos adicionar
 * novos algoritmos sem mudar o contexto) e Fechado para Modificação.
 */
public interface RiskAlgorithmStrategy {

    /**
     * Executa o cálculo de risco específico da estratégia.
     * @param data O contexto financeiro complexo necessário para o cálculo.
     * @return Um objeto RiskResult encapsulando o resultado.
     */
    RiskResult calculateRisk(FinancialContextData data);
}