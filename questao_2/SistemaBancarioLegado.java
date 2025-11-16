package questao_2;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * [PADRÃO ADAPTER] - O "Adaptee".
 *
 * JUSTIFICATIVA: Esta é a classe legada que NÃO podemos modificar.
 * Ela tem uma interface incompatível (usa HashMap) e
 * tipos de dados obsoletos (códigos de moeda).
 */
public class SistemaBancarioLegado {

    // Resposta legada, também complexa (usando Map)
    public Map<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("\n--- [LEGADO] Recebendo transação no sistema legado ---");
        System.out.println("[LEGADO] Parâmetros brutos: " + parametros);

        Map<String, Object> respostaLegada = new HashMap<>();

        // Validação dos campos obrigatórios (incluindo o que falta no moderno)
        if (!parametros.containsKey("CARTAO_NUM") ||
            !parametros.containsKey("VALOR_TOTAL") ||
            !parametros.containsKey("CODIGO_MOEDA") ||
            !parametros.containsKey("ID_TERMINAL")) { // <-- Campo obrigatório extra
            
            System.out.println("[LEGADO] ERRO: Parâmetros obrigatórios ausentes.");
            respostaLegada.put("STATUS_CODE", 500); // 500 = Erro interno
            respostaLegada.put("MSG", "FALHA NA VALIDACAO DE PARAMETROS");
            return respostaLegada;
        }

        // Lógica dummy de processamento
        System.out.println("[LEGADO] Processando transação para o terminal: " + parametros.get("ID_TERMINAL"));
        
        // Simula a transação
        boolean sucesso = (double) parametros.get("VALOR_TOTAL") < 1000;
        String id = UUID.randomUUID().toString().substring(0, 8);

        respostaLegada.put("STATUS_CODE", sucesso ? 200 : 403); // 200=OK, 403=Proibido
        respostaLegada.put("ID_GLOBAL", id);
        respostaLegada.put("MSG", sucesso ? "APROVADA" : "REJEITADA - LIMITE EXCEDIDO");
        
        System.out.println("--- [LEGADO] Transação finalizada ---");
        return respostaLegada;
    }
}