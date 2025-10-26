import java.util.List;

/**
 * Gera relatórios financeiros dividindo responsabilidades em métodos menores.
 * Cada método tem uma responsabilidade única e clara.
 */
public class RelatorioFinanceiroRefatorado {
    
    private static final String SEPARADOR = "===========================";
    
    public void gerarRelatorio(List<String> clientes, List<Double> saldos) {
        imprimirCabecalho();
        imprimirLinhas(clientes, saldos);
        imprimirRodape();
    }
    
    private void imprimirCabecalho() {
        System.out.println("=== Relatório Financeiro ===");
    }
    
    private void imprimirLinhas(List<String> clientes, List<Double> saldos) {
        for (int i = 0; i < clientes.size(); i++) {
            String linha = formatarLinhaCliente(clientes.get(i), saldos.get(i));
            System.out.println(linha);
        }
    }
    
    private String formatarLinhaCliente(String cliente, Double saldo) {
        return "Cliente: " + cliente + " - Saldo: R$ " + saldo;
    }
    
    private void imprimirRodape() {
        System.out.println(SEPARADOR);
        System.out.println("Fim do Relatório");
    }
}
