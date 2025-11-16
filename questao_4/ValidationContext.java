package questao_4;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * [PADRÃO CONTEXT OBJECT]
 * JUSTIFICATIVA: Este objeto transporta os dados (a NFe) e o estado
 * (erros, falhas) através da pipeline. Isso evita que os validadores
 * tenham estado próprio e que a pipeline precise de variáveis globais.
 */
public class ValidationContext {
    private final String nfeDocument; // Simula o documento
    private final List<String> errors = new ArrayList<>();
    private int failureCount = 0;
    
    // JUSTIFICATIVA (Requisito Rollback):
    // Uma pilha é a estrutura perfeita para rollback (LIFO).
    // O último que executou é o primeiro a ser desfeito.
    private final Stack<IValidator> rollbackStack = new Stack<>();

    public ValidationContext(String nfeDocument) {
        this.nfeDocument = nfeDocument;
    }

    // --- Métodos de controle de estado ---

    public void addError(String validatorName, String message) {
        String errorMsg = String.format("[%s] FALHA: %s", validatorName, message);
        System.out.println(errorMsg);
        this.errors.add(errorMsg);
        this.failureCount++;
    }

    public int getFailureCount() { return failureCount; }
    public boolean hasFailed() { return failureCount > 0; }
    public String getNfeDocument() { return nfeDocument; }

    // --- Métodos para Rollback ---
    
    public void pushForRollback(IValidator validator) {
        this.rollbackStack.push(validator);
    }
    
    public void performRollbacks() {
        System.out.println("\n--- INICIANDO ROLLBACKS ---");
        while (!this.rollbackStack.isEmpty()) {
            IValidator validator = this.rollbackStack.pop();
            validator.rollback(this);
        }
        System.out.println("--- ROLLBACKS CONCLUÍDOS ---");
    }
}
