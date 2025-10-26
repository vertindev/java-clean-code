import java.util.List;

/**
 * CÓDIGO ORIGINAL - NÃO É UMA BOA PRÁTICA
 */
public class RelatorioFinanceiroAntigo {
    public void gerarRelatorio(List clientes, List saldos) {
        System.out.println("=== Relatório Financeiro ===");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println("Cliente: " + clientes.get(i) + " - Saldo: R$ " + saldos.get(i));
        }
        System.out.println("===========================");
        System.out.println("Fim do Relatório");
    }
}
