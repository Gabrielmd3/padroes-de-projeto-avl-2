package questao_3;

public class EstadoDesligada extends AbstractUsinaState {
    @Override
    public String getStatusName() { return "DESLIGADA"; }

    @Override
    public void requestStartup(Usina usina) {
        System.out.println("Iniciando reator. Aquecendo...");
        usina.setSistemaResfriamentoOK(true); // Reset
        usina.setState(new EstadoOperacaoNormal());
    }
    
    // Ignora outros eventos (temp, falha) pois está desligada
}
