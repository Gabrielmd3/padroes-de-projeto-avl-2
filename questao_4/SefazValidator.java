package questao_4;

public class SefazValidator extends AbstractValidator {
    @Override public String getName() { return "ConsultaSEFAZ"; }
    @Override public boolean requiresSuccessToRun() { return true; } // RESTRITO!
    @Override public int getTimeoutMillis() { return 2000; } // Timeout de 2s

    @Override
    public void execute(ValidationContext context) {
        System.out.println("Consultando SEFAZ online (pode demorar)...");
        // Simula uma chamada de rede demorada
        simulateWork(1500); 
        
        // SIMULAÇÃO DE 2a FALHA
        context.addError(getName(), "SEFAZ retornou erro de lote");
        // (Para testar o timeout, mude simulateWork para 3000)
    }
}
