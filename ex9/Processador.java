/**
 * Processa dados de entrada.
 * Realiza tratamento de dados null-safe.
 */
public class Processador {
    
    public void executar(String dado) {
        if (dado != null) {
            System.out.println("Processando: " + dado);
        }
    }
}
