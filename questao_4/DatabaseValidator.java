package questao_4;

public class DatabaseValidator extends AbstractValidator {
    @Override public String getName() { return "BancoDados (Duplicidade)"; }
    @Override public boolean requiresSuccessToRun() { return true; } // RESTRITO!

    @Override
    public void execute(ValidationContext context) {
        simulateWork(400);
        System.out.println("Verificando duplicidade no DB...");
        
        // JUSTIFICATIVA (Requisito Rollback):
        // Simulamos a "inserção" (ex: reserva de número)
        // e nos adicionamos à pilha de rollback do contexto.
        System.out.println("[DB] Inserindo registro 'PENDENTE'...");
        context.pushForRollback(this);
        
        System.out.println("[DB] Verificação de duplicidade... OK");
    }
    
    @Override
    public void rollback(ValidationContext context) {
        // JUSTIFICATIVA (Requisito Rollback):
        // Esta é a lógica de 'undo'.
        System.out.println("[DB-ROLLBACK] Deletando registro 'PENDENTE'...");
    }
}
