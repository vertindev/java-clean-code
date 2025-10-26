/**
 * Exemplo de uso do sistema de pagamento com tratamento de exceções.
 */
public class ExemploUso {
    
    public static void main(String[] args) {
        Pagamento pagamento = new Pagamento();
        
        try {
            pagamento.processarPagamento(100.0, "cartao");
        } catch (MetodoPagamentoInvalidoException e) {
            System.err.println("Método inválido: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Parâmetro inválido: " + e.getMessage());
        }
    }
}
