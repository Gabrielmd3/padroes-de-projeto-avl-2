package questao_1;
/**
 * [POJO] Versão "clássica" (pré-Java 16) do FinancialContextData.
 */
public final class FinancialContextData {

    private final double portfolioValue;
    private final double confidenceLevel;
    private final int timeHorizonDays;
    private final String marketSector;

    public FinancialContextData(double portfolioValue, double confidenceLevel, int timeHorizonDays, String marketSector) {
        this.portfolioValue = portfolioValue;
        this.confidenceLevel = confidenceLevel;
        this.timeHorizonDays = timeHorizonDays;
        this.marketSector = marketSector;
    }

    // --- Getters ---

    public double getPortfolioValue() {
        return portfolioValue;
    }

    public double getConfidenceLevel() {
        return confidenceLevel;
    }

    public int getTimeHorizonDays() {
        return timeHorizonDays;
    }

    public String getMarketSector() {
        return marketSector;
    }
}