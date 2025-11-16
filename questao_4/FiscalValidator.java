package questao_4;

public class FiscalValidator extends AbstractValidator {
    @Override public String getName() { return "RegrasFiscais"; }
    @Override public boolean requiresSuccessToRun() { return true; } // RESTRITO!

    @Override
    public void execute(ValidationContext context) {
        simulateWork(300);
        System.out.println("Validando Regras Fiscais (Impostos)... OK");
    }
}
