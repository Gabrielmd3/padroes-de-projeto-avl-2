package questao_4;

// File: ValidationPipeline.java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * [PADRÃO PIPELINE / ORQUESTRADOR]
 *
 * JUSTIFICATIVA (SOLID - OCP/DIP): Esta classe gerencia a
 * execução da cadeia. Ela depende da abstração 'IValidator'
 * e é aberta para extensão (pode-se adicionar validadores)
 * sem modificar seu código.
 *
 * JUSTIFICATIVA (Requisitos): Implementa a lógica transversal
 * de Circuit Breaker, Timeout e Rollback.
 */
public class ValidationPipeline {
    private final List<IValidator> validators = new ArrayList<>();
    private final int CIRCUIT_BREAKER_LIMIT = 3;

    public void addValidator(IValidator validator) {
        this.validators.add(validator);
    }

    public ValidationContext run(ValidationContext context) {
        System.out.println("--- INICIANDO PIPELINE DE VALIDACÃO ---");
        
        // JUSTIFICATIVA (Timeout):
        // Para implementar timeout *real*, precisamos de threads.
        // Um Executor de 1 thread garante a ordem e nos dá o controle.
        ExecutorService executor = Executors.newSingleThreadExecutor();

        for (IValidator validator : validators) {
            
            // 1. LÓGICA DE CIRCUIT BREAKER
            if (context.getFailureCount() >= CIRCUIT_BREAKER_LIMIT) {
                System.out.println(
                    String.format("\n[CIRCUIT BREAKER] Limite de %d falhas atingido. Interrompendo pipeline.",
                    CIRCUIT_BREAKER_LIMIT)
                );
                break; // Interrompe a cadeia
            }

            // 2. LÓGICA CONDICIONAL
            if (validator.requiresSuccessToRun() && context.hasFailed()) {
                System.out.println(
                    String.format("[PIPELINE] Pulando '%s' (condicional)", validator.getName())
                );
                continue; // Pula este validador
            }

            // 3. LÓGICA DE TIMEOUT E EXECUÇÃO
            System.out.println("\nExecutando: " + validator.getName());
            Future<?> future = executor.submit(() -> validator.execute(context));
            
            try {
                // Tenta 'pegar' o resultado da thread, esperando o timeout
                future.get(validator.getTimeoutMillis(), TimeUnit.MILLISECONDS);
            } catch (TimeoutException e) {
                future.cancel(true); // Interrompe a thread
                context.addError(validator.getName(), "Execução excedeu o timeout de " + validator.getTimeoutMillis() + "ms");
            } catch (Exception e) {
                context.addError(validator.getName(), "Erro inesperado: " + e.getMessage());
            }
        }
        
        executor.shutdown(); // Desliga o pool de threads

        // 4. LÓGICA DE ROLLBACK (Pós-execução)
        if (context.hasFailed()) {
            context.performRollbacks();
        }

        System.out.println("\n--- PIPELINE FINALIZADA ---");
        return context;
    }
}