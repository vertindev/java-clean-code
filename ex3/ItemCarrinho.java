/**
 * Representa um item no carrinho de compras.
 * Agrupa dados relacionados (produto, preço, quantidade) em um único objeto.
 */
public class ItemCarrinho {
    private final String produto;
    private final double preco;
    private final int quantidade;
    
    public ItemCarrinho(String produto, double preco, int quantidade) {
        if (produto == null || produto.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva");
        }
        
        this.produto = produto;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    
    public String getProduto() {
        return produto;
    }
    
    public double getPreco() {
        return preco;
    }
    
    public int getQuantidade() {
        return quantidade;
    }
    
    public double getSubtotal() {
        return preco * quantidade;
    }
}
