package questao_1;
/**
 * [POJO] Versão "clássica" (pré-Java 16) do RiskResult.
 * Use esta classe se você estiver compilando com Java 8, 11, etc.
 *
 * É uma classe imutável padrão (campos privados 'final',
 * um construtor e getters).
 */
public final class RiskResult {
    
    private final String algorithmName;
    private final String analysisNotes;
    private final double calculatedRisk;

    public RiskResult(String algorithmName, String analysisNotes, double calculatedRisk) {
        this.algorithmName = algorithmName;
        this.analysisNotes = analysisNotes;
        this.calculatedRisk = calculatedRisk;
    }

    // --- Getters ---

    public String getAlgorithmName() {
        return algorithmName;
    }

    public String getAnalysisNotes() {
        return analysisNotes;
    }

    public double getCalculatedRisk() {
        return calculatedRisk;
    }

    /**
     * O 'record' gera o toString() automaticamente.
     * Nós precisamos adicioná-lo manualmente para que o
     * System.out.println() no Main funcione de forma legível.
     */
    @Override
    public String toString() {
        return "RiskResult[" +
               "algorithmName='" + algorithmName + '\'' +
               ", analysisNotes='" + analysisNotes + '\'' +
               ", calculatedRisk=" + calculatedRisk +
               ']';
    }
}