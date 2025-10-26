import java.util.HashMap;
import java.util.Map;

/**
 * Serviço: Gerencia operações bancárias.
 * Responsável por criar contas e transferências.
 */
public class ServicoBancario {
    private final Map<String, Conta> contas;
    
    public ServicoBancario() {
        this.contas = new HashMap<>();
    }
    
    public void criarConta(String titular, double saldoInicial) {
        Conta conta = new Conta(titular, saldoInicial);
        contas.put(titular, conta);
    }
    
    public void transferir(String origem, String destino, double valor) {
        Conta contaOrigem = buscarConta(origem);
        Conta contaDestino = buscarConta(destino);
        
        validarTransferencia(contaOrigem, contaDestino, valor);
        executarTransferencia(contaOrigem, contaDestino, valor);
    }
    
    private Conta buscarConta(String titular) {
        Conta conta = contas.get(titular);
        if (conta == null) {
            throw new IllegalArgumentException("Conta '" + titular + "' não encontrada");
        }
        return conta;
    }
    
    private void validarTransferencia(Conta origem, Conta destino, double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor da transferência deve ser positivo");
        }
        if (origem.getSaldo() < valor) {
            throw new IllegalStateException("Saldo insuficiente na conta de origem");
        }
    }
    
    private void executarTransferencia(Conta origem, Conta destino, double valor) {
        origem.debitar(valor);
        destino.creditar(valor);
    }
    
    public Conta buscarContaPorTitular(String titular) {
        return contas.get(titular);
    }
}
