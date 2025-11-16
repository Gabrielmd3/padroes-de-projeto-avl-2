package questao_1;
/**
 * [PADRÃO STRATEGY] - Estratégia Concreta 2.
 *
 * JUSTIFICATIVA (SOLID - Single Responsibility):
 * Esta classe foca exclusivamente no cálculo do Expected Shortfall (ES).
 */
public class ExpectedShortfallStrategy implements RiskAlgorithmStrategy {
    @Override
    public RiskResult calculateRisk(FinancialContextData data) {
        // --- CÁLCULO DUMMY ---
        System.out
                .println("LOG: Executando Expected Shortfall (ES) com " + data.getConfidenceLevel() + " de confiança.");
        double dummyRisk = data.getPortfolioValue() * (1.2 - data.getConfidenceLevel())
                * Math.sqrt(data.getTimeHorizonDays());
        // --- FIM DO CÁLCULO DUMMY ---

        return new RiskResult(
                "Expected Shortfall (ES)",
                "Cálculo da perda esperada além do VaR.",
                dummyRisk);
    }
}