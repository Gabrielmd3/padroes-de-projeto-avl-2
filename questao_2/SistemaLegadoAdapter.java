package questao_2;
import java.util.HashMap;
import java.util.Map;

/**
 * [PADRÃO ADAPTER] - O Adapter Concreto.
 *
 * JUSTIFICATIVA (SOLID - Single Responsibility):
 * A única responsabilidade desta classe é a TRADUÇÃO.
 * Ela traduz a chamada moderna (autorizar) para a chamada legada
 * (processarTransacao) e traduz a resposta legada (Map)
 * para a resposta moderna (AutorizacaoResultado).
 *
 * JUSTIFICATIVA (SOLID - Liskov):
 * Esta classe implementa "ProcessadorTransacoes", então ela pode
 * ser usada em qualquer lugar que espere essa interface.
 */
public class SistemaLegadoAdapter implements ProcessadorTransacoes {

    // O Adapter "contém" uma instância do sistema que ele adapta
    private final SistemaBancarioLegado legado;

    public SistemaLegadoAdapter(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    @Override
    public AutorizacaoResultado autorizar(String cartao, double valor, String moeda) {
        
        // --- 1. TRADUÇÃO DA REQUISIÇÃO (Moderno -> Legado) ---
        HashMap<String, Object> parametrosLegados = new HashMap<>();
        
        // 1.1 Mapeamento direto
        parametrosLegados.put("CARTAO_NUM", cartao);
        parametrosLegados.put("VALOR_TOTAL", valor);

        // 1.2 Mapeamento com transformação (Restrição de Moeda)
        parametrosLegados.put("CODIGO_MOEDA", this.converterMoedaParaCodigo(moeda));

        // 1.3 Mapeamento com dados fixos (Restrição de campo obrigatório)
        // JUSTIFICATIVA: O sistema legado exige um "ID_TERMINAL"
        // que não existe na interface moderna. O Adapter o preenche
        // com um valor padrão para satisfazer o contrato do legado.
        parametrosLegados.put("ID_TERMINAL", "TERM_WEB_001");

        // --- 2. CHAMADA AO SISTEMA LEGADO ---
        Map<String, Object> respostaLegada = this.legado.processarTransacao(parametrosLegados);

        // --- 3. TRADUÇÃO DA RESPOSTA (Legado -> Moderno) ---
        // (A Restrição "bidirecional" é cumprida aqui)
        return this.converterRespostaParaModerno(respostaLegada);
    }

    /**
     * Método auxiliar privado para a lógica de tradução.
     * (SOLID: Coesão - mantém a lógica de conversão de moeda
     * encapsulada dentro do adaptador).
     */
    private int converterMoedaParaCodigo(String moeda) {
        switch (moeda.toUpperCase()) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
            default: return 0; // Código para "desconhecido"
        }
    }

    /**
     * Método auxiliar privado para a lógica de tradução da resposta.
     */
    private AutorizacaoResultado converterRespostaParaModerno(Map<String, Object> respostaLegada) {
        try {
            int statusCode = (int) respostaLegada.get("STATUS_CODE");
            String id = (String) respostaLegada.get("ID_GLOBAL");
            String msg = (String) respostaLegada.get("MSG");

            boolean aprovada = (statusCode == 200);

            return new AutorizacaoResultado(id, aprovada, msg);

        } catch (Exception e) {
            // Tratamento de erro caso a resposta legada seja inválida
            return new AutorizacaoResultado("N/A", false, "Falha ao traduzir resposta do legado: " + e.getMessage());
        }
    }
}