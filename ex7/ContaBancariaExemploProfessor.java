/**
 * CÓDIGO ORIGINAL - NÃO É UMA BOA PRÁTICA
 */
public class ContaBancariaAntiga {
    private String titular;
    private double saldo;
    
    public ContaBancariaAntiga(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }
    
    public void depositar(double valor) {
        saldo += valor;
    }
    
    public void sacar(double valor) {
        saldo -= valor;
    }
    
    public double getSaldo() {
        return saldo;
    }
}
