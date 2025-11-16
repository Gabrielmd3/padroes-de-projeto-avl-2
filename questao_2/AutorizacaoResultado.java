package questao_2;
/**
 * [POJO] A classe de resposta moderna, limpa e fácil de usar.
 */
public final class AutorizacaoResultado {
    private final String idTransacao;
    private final boolean aprovada;
    private final String mensagem;

    public AutorizacaoResultado(String idTransacao, boolean aprovada, String mensagem) {
        this.idTransacao = idTransacao;
        this.aprovada = aprovada;
        this.mensagem = mensagem;
    }

    // Getters...
    public String getIdTransacao() { return idTransacao; }
    public boolean isAprovada() { return aprovada; }
    public String getMensagem() { return mensagem; }

    @Override
    public String toString() {
        return "AutorizacaoResultado[" +
               "idTransacao='" + idTransacao + '\'' +
               ", aprovada=" + aprovada +
               ", mensagem='" + mensagem + '\'' +
               ']';
    }
}