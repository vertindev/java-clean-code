/**
 * Representa um pedido no sistema.
 * 
 * Esta classe encapsula um pedido com ID único, descrição e valor.
 * O ID é gerado externamente e deve ser único no contexto do sistema.
 * Valores negativos não são permitidos para o valor do pedido.
 */
public class Pedido {
    private final int id;
    private final String descricao;
    private final double valor;
    
    public Pedido(int id, String descricao, double valor) {
        validarParametros(id, descricao, valor);
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
    }
    
    public int getId() {
        return id;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public double getValor() {
        return valor;
    }
    
    private void validarParametros(int id, String descricao, double valor) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID deve ser positivo");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição não pode ser vazia");
        }
        if (valor < 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo");
        }
    }
}
