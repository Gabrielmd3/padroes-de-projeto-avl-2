package questao_4;

public class SchemaValidator extends AbstractValidator {
    @Override public String getName() { return "SchemaXML"; }

    @Override
    public void execute(ValidationContext context) {
        simulateWork(50); // Rápido
        System.out.println("Validando Schema XML... OK");
    }
}
