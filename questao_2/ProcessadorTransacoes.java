package questao_2;
/**
 * [PADRÃO ADAPTER] - A Interface Alvo (Target Interface).
 *
 * JUSTIFICATIVA: Esta é a interface moderna e limpa que nosso
 * sistema cliente deseja usar. Ela abstrai a complexidade do
 * sistema legado.
 */
public interface ProcessadorTransacoes {
    
    AutorizacaoResultado autorizar(String cartao, double valor, String moeda);
}