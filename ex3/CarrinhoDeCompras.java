import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia um carrinho de compras com itens que têm nome, preço e quantidade.
 * 
 * Responsabilidades:
 * - Adicionar itens ao carrinho
 * - Calcular o total da compra
 * 
 * Não é responsável por:
 * - Como o total será exibido (delegado ao Presenter)
 * - Validação de dados individuais (delegado ao ItemCarrinho)
 */
public class CarrinhoDeCompras {
    private final List<ItemCarrinho> itens;
    
    public CarrinhoDeCompras() {
        this.itens = new ArrayList<>();
    }
    
    public void adicionarProduto(String produto, double preco, int quantidade) {
        ItemCarrinho item = new ItemCarrinho(produto, preco, quantidade);
        itens.add(item);
    }
    
    public double calcularTotal() {
        return itens.stream()
            .mapToDouble(ItemCarrinho::getSubtotal)
            .sum();
    }
    
    public void gerarRelatorio(Presenter presenter) {
        double total = calcularTotal();
        presenter.mostrarTotal(total);
    }
    
    public List<ItemCarrinho> getItens() {
        return new ArrayList<>(itens); // Retorna cópia defensiva
    }
    
    public boolean estaVazio() {
        return itens.isEmpty();
    }
    
    public int getQuantidadeItens() {
        return itens.size();
    }
}
