/**
 * Exceção customizada para erros de pagamento.
 */
public class MetodoPagamentoInvalidoException extends IllegalArgumentException {
    public MetodoPagamentoInvalidoException(String metodo) {
        super("Método de pagamento inválido: " + metodo + ". Métodos aceitos: cartao, boleto");
    }
}
