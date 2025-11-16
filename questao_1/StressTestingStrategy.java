package questao_1;

/**
 * [PADRÃO STRATEGY] - Estratégia Concreta 3.
 *
 * JUSTIFICATIVA (SOLID - Single Responsibility):
 * Esta classe foca exclusivamente na simulação de Stress Testing.
 */
public class StressTestingStrategy implements RiskAlgorithmStrategy {
    @Override
    public RiskResult calculateRisk(FinancialContextData data) {
        // --- CÁLCULO DUMMY ---
        // MUDANÇA: Usando getters
        System.out.println("LOG: Executando Stress Testing no portfólio de " + data.getPortfolioValue());
        double dummyRisk = data.getPortfolioValue() * 0.35; // Perda de 35% simulada
        // --- FIM DO CÁLCULO DUMMY ---

        return new RiskResult(
                "Stress Testing",
                "Simulação de cenário de crise (ex: perda de 35%).",
                dummyRisk);
    }
}