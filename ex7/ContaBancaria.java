/**
 * Representa uma conta bancária com validações e contratos explícitos.
 * Previne estados inválidos através de validações rigorosas.
 */
public class ContaBancaria {
    private String titular;
    private double saldo;
    
    public ContaBancaria(String titular, double saldo) {
        validarTitular(titular);
        validarSaldoInicial(saldo);
        this.titular = titular;
        this.saldo = saldo;
    }
    
    public void depositar(double valor) {
        validarValorPositivo(valor, "Valor de depósito");
        this.saldo += valor;
    }
    
    public void sacar(double valor) {
        validarValorPositivo(valor, "Valor de saque");
        validarSaldoSuficiente(valor);
        this.saldo -= valor;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public String getTitular() {
        return titular;
    }
    
    private void validarTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("Titular não pode ser vazio ou nulo");
        }
    }
    
    private void validarSaldoInicial(double saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("Saldo inicial não pode ser negativo");
        }
    }
    
    private void validarValorPositivo(double valor, String tipoOperacao) {
        if (valor <= 0) {
            throw new IllegalArgumentException(tipoOperacao + " deve ser positivo e maior que zero");
        }
    }
    
    private void validarSaldoSuficiente(double valor) {
        if (valor > this.saldo) {
            throw new IllegalStateException(
                String.format("Saldo insuficiente. Saldo atual: R$ %.2f, valor solicitado: R$ %.2f", 
                    saldo, valor)
            );
        }
    }
}
