package questao_4;

// File: Main.java
public class Main {
    public static void main(String[] args) {
        // 1. Criar a Pipeline e adicionar os validadores
        ValidationPipeline pipeline = new ValidationPipeline();
        
        pipeline.addValidator(new SchemaValidator());
        pipeline.addValidator(new CertificateValidator()); // Vai falhar (Falha 1)
        
        // Estes serão pulados por causa da falha 1
        pipeline.addValidator(new FiscalValidator()); 
        pipeline.addValidator(new DatabaseValidator()); // (Este faria o rollback)
        
        // Este também será pulado
        pipeline.addValidator(new SefazValidator()); 
        
        // Este vai rodar (não é condicional) e falhar (Falha 2)
        pipeline.addValidator(new FinalSanityCheckValidator()); 
        
        // Este não rodará, pois o Circuit Breaker (limite 2)
        // será atingido ANTES dele. Vamos mudar o limite para 3.

        /*
         * Cenário de Teste Corrigido:
         * 1. Schema (OK)
         * 2. Certificado (FALHA 1)
         * 3. Fiscal (PULADO)
         * 4. DB (PULADO)
         * 5. SEFAZ (PULADO)
         * 6. Sanity Check (FALHA 2)
         * 7. Adicionamos mais um validador para testar o Breaker
         */
         
        System.out.println("--- CENÁRIO 1: CIRCUIT BREAKER E ROLLBACK ---");
         
        ValidationPipeline pipeline2 = new ValidationPipeline();
        pipeline2.addValidator(new SchemaValidator()); // OK
        pipeline2.addValidator(new CertificateValidator()); // FALHA 1
        pipeline2.addValidator(new FiscalValidator()); // PULADO
        pipeline2.addValidator(new DatabaseValidator()); // PULADO (Não haverá rollback)
        pipeline2.addValidator(new SefazValidator()); // PULADO
        pipeline2.addValidator(new FinalSanityCheckValidator()); // FALHA 2
        pipeline2.addValidator(new FinalSanityCheckValidator()); // FALHA 3 (Atinge o limite)
        pipeline2.addValidator(new SchemaValidator()); // Este será INTERROMPIDO pelo breaker

        ValidationContext context = new ValidationContext("<xml>...</xml>");
        pipeline2.run(context);

        System.out.println("\nResultado Final: " + (context.hasFailed() ? "REPROVADA" : "APROVADA"));
        System.out.println("Total de falhas: " + context.getFailureCount());
        
        
        System.out.println("\n\n--- CENÁRIO 2: TESTE DE ROLLBACK ---");
        
        ValidationPipeline pipeline3 = new ValidationPipeline();
        pipeline3.addValidator(new SchemaValidator()); // OK
        // (Vamos fingir que o certificado passou)
        pipeline3.addValidator(new DatabaseValidator()); // OK (Insere e agenda rollback)
        pipeline3.addValidator(new SefazValidator()); // FALHA 1 (Falha *depois* do DB)
        
        ValidationContext context3 = new ValidationContext("<xml_ok>...</xml_ok>");
        pipeline3.run(context3);
        
        System.out.println("\nResultado Final: " + (context3.hasFailed() ? "REPROVADA" : "APROVADA"));
        System.out.println("Total de falhas: " + context3.getFailureCount());
    }
}