package questao_4;

/**
 * [PADRÃO COMMAND]
 * JUSTIFICATIVA: Define uma interface comum para todos os validadores
 * (comandos). Isso permite que a pipeline trate todos de forma uniforme.
 * A inclusão de 'rollback' e 'requiresSuccessToRun'
 * torna o padrão Command poderoso o suficiente para nossos requisitos.
 */
public interface IValidator {
    
    String getName();

    /**
     * Executa a validação. Modifica o context se houver erro.
     */
    void execute(ValidationContext context);
    
    /**
     * Desfaz o que 'execute' fez.
     * A maioria dos validadores terá um rollback vazio.
     */
    void rollback(ValidationContext context);
    
    /**
     * JUSTIFICATIVA (Requisito Condicional):
     * Sinaliza para a pipeline que este validador
     * só deve rodar se tudo até agora estiver OK.
     */
    boolean requiresSuccessToRun();
    
    /**
     * JUSTIFICATIVA (Requisito Timeout):
     * Define o timeout individual deste validador.
     */
    int getTimeoutMillis();
}
