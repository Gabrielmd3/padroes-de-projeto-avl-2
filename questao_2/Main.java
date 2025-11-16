package questao_2;

public class Main {
    public static void main(String[] args) {
        // 1. O sistema legado existe, inacessível para nós diretamente
        SistemaBancarioLegado bancoLegado = new SistemaBancarioLegado();

        // 2. Instanciamos nosso Adapter, "embrulhando" o sistema legado
        // JUSTIFICATIVA (SOLID - Dependency Inversion):
        // A variável 'processador' é do tipo da ABSTRAÇÃO,
        // não da implementação concreta.
        ProcessadorTransacoes processador = new SistemaLegadoAdapter(bancoLegado);

        // 3. O Cliente faz a chamada usando a interface MODERNA.
        System.out.println("CLIENTE: Solicitando autorização para BRL...");
        AutorizacaoResultado res1 = processador.autorizar("1234-5678", 150.75, "BRL");
        System.out.println("CLIENTE: Resposta recebida (limpa): " + res1);

        System.out.println("---");

        // 4. O Cliente faz outra chamada (que será rejeitada pelo legado)
        System.out.println("CLIENTE: Solicitando autorização para USD...");
        AutorizacaoResultado res2 = processador.autorizar("8765-4321", 2500.00, "USD");
        System.out.println("CLIENTE: Resposta recebida (limpa): " + res2);
    }
}
