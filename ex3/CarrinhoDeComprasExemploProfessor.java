import java.util.ArrayList;
import java.util.List;

/**
 * CÓDIGO ORIGINAL - NÃO É UMA BOA PRÁTICA
 */
public class CarrinhoDeComprasAntigo {
    private List produtos;
    private List precos;
    private List quantidades;
    
    public CarrinhoDeComprasAntigo() {
        produtos = new ArrayList < > ();
        precos = new ArrayList < > ();
        quantidades = new ArrayList < > ();
    }
    
    public void adicionarProduto(String produto, double preco, int quantidade) {
        produtos.add(produto);
        precos.add(preco);
        quantidades.add(quantidade);
    }
    
    public void calcularTotal() {
        double total = 0;
        for (int i = 0; i < produtos.size(); i++) {
            total += precos.get(i) * quantidades.get(i);
        }
        System.out.println("Total da compra: R$ " + total);
    }
}
