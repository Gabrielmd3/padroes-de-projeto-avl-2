package questao_4;

public abstract class AbstractValidator implements IValidator {
    
    // Implementações padrão
    @Override
    public void rollback(ValidationContext context) {
        // A maioria não faz rollback
    }

    @Override
    public boolean requiresSuccessToRun() {
        // Por padrão, rodamos mesmo com falhas anteriores
        return false;
    }

    @Override
    public int getTimeoutMillis() {
        return 1000; // Timeout padrão de 1 segundo
    }

    // Simula um trabalho demorado
    protected void simulateWork(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
