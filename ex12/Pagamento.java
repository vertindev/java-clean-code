/**
 * Exceção customizada para erros de pagamento.
 */
public class MetodoPagamentoInvalidoException extends IllegalArgumentException {
    public MetodoPagamentoInvalidoException(String metodo) {
        super("Método de pagamento inválido: " + metodo + ". Métodos aceitos: cartao, boleto");
    }
}

/**
 * Processador de pagamento com tratamento de exceções.
 */
public class Pagamento {
    
    private static final String CARTAO = "cartao";
    private static final String BOLETO = "boleto";
    
    public void processarPagamento(double valor, String metodo) {
        validarParametros(valor, metodo);
        
        if (CARTAO.equalsIgnoreCase(metodo)) {
            processarCartao(valor);
        } else if (BOLETO.equalsIgnoreCase(metodo)) {
            processarBoleto(valor);
        } else {
            throw new MetodoPagamentoInvalidoException(metodo);
        }
    }
    
    private void validarParametros(double valor, String metodo) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        if (metodo == null || metodo.trim().isEmpty()) {
            throw new IllegalArgumentException("Método de pagamento não pode ser vazio");
        }
    }
    
    private void processarCartao(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado via cartão.");
    }
    
    private void processarBoleto(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado via boleto.");
    }
}
