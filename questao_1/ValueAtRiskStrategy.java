package questao_1;

/**
 * [PADRÃO STRATEGY] - Estratégia Concreta 1.
 *
 * JUSTIFICATIVA (SOLID - Single Responsibility):
 * Esta classe tem uma única responsabilidade: implementar o cálculo
 * (dummy) do Value at Risk (VaR). Ela não se preocupa com a
 * gestão de dados ou quando ela é chamada.
 */
public class ValueAtRiskStrategy implements RiskAlgorithmStrategy {
    @Override
    public RiskResult calculateRisk(FinancialContextData data) {
        // --- CÁLCULO DUMMY ---
        System.out.println("LOG: Executando Value at Risk (VaR) para o setor " + data.getMarketSector());
        double dummyRisk = data.getPortfolioValue() * (1.0 - data.getConfidenceLevel())
                * Math.sqrt(data.getTimeHorizonDays());
        // --- FIM DO CÁLCULO DUMMY ---

        return new RiskResult(
                "Value at Risk (VaR)",
                "Cálculo baseado no nível de confiança e valor do portfólio.",
                dummyRisk);
    }
}