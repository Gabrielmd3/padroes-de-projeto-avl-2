package questao_4;

public class CertificateValidator extends AbstractValidator {
    @Override public String getName() { return "CertificadoDigital"; }
    @Override public int getTimeoutMillis() { return 500; } // Mais rápido

    @Override
    public void execute(ValidationContext context) {
        simulateWork(200);
        // SIMULAÇÃO DE FALHA
        context.addError(getName(), "Certificado expirado");
    }
}
