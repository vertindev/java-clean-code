public class ExemploUso {
    public static void main(String[] args) {
        // Criar carrinho e adicionar produtos
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarProduto("Notebook", 2500.00, 1);
        carrinho.adicionarProduto("Mouse", 50.00, 2);
        carrinho.adicionarProduto("Teclado", 150.00, 1);
        
        // Gerar relatório no console
        carrinho.gerarRelatorio(new PresenterConsole());
        
        // Calcular total sem exibir (útil para APIs, validações, etc.)
        double total = carrinho.calcularTotal();
        System.out.println("\nTotal calculado: R$ " + String.format("%.2f", total));
    }
}
