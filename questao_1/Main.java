package questao_1;

public class Main {
    public static void main(String[] args) {
        // 1. Criar o "contexto complexo"
        FinancialContextData data = new FinancialContextData(
            1_000_000.00, // $1M
            0.95,         // 95% confiança
            10,           // 10 dias
            "TECNOLOGIA"
        );

        // 2. Criar o Orquestrador (Contexto)
        RiskAnalysisContext analysisContext = new RiskAnalysisContext(data);

        // 3. Cenário de Negócios 1: "Análise padrão é VaR"
        analysisContext.setStrategy(new ValueAtRiskStrategy());
        RiskResult result1 = analysisContext.performAnalysis();
        System.out.println("Resultado 1: " + result1);

        // 4. Cenário de Negócios 2: "Para relatórios regulatórios, precisamos de ES"
        // O cliente muda o algoritmo dinamicamente.
        analysisContext.setStrategy(new ExpectedShortfallStrategy());
        RiskResult result2 = analysisContext.performAnalysis();
        System.out.println("Resultado 2: " + result2);

        // 5. Cenário de Negócios 3: "Simulação de crise de mercado"
        // O cliente muda novamente.
        analysisContext.setStrategy(new StressTestingStrategy());
        RiskResult result3 = analysisContext.performAnalysis();
        System.out.println("Resultado 3: " + result3);
    }
}