package questao_4;

public class FinalSanityCheckValidator extends AbstractValidator {
    @Override public String getName() { return "SanityCheckFinal"; }
    @Override public boolean requiresSuccessToRun() { return false; } // Roda sempre

    @Override
    public void execute(ValidationContext context) {
        simulateWork(10);
        // SIMULAÇÃO DE 3a FALHA
        context.addError(getName(), "Header de metadados inválido");
    }
}
