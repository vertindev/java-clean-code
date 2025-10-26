/**
 * Modelo: Representa uma conta bancária.
 * Responsável por manter saldo e titular.
 */
public class Conta {
    private final String titular;
    private double saldo;
    
    public Conta(String titular, double saldoInicial) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("Titular não pode ser vazio");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial não pode ser negativo");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
    }
    
    public String getTitular() {
        return titular;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public void debitar(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor de débito deve ser positivo");
        }
        if (valor > saldo) {
            throw new IllegalStateException("Saldo insuficiente");
        }
        this.saldo -= valor;
    }
    
    public void creditar(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor de crédito deve ser positivo");
        }
        this.saldo += valor;
    }
}
