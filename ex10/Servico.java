/**
 * Serviço de processamento com tratamento adequado de erros.
 */
public class Servico {
    
    public void processar(String dado) {
        try {
            validarDado(dado);
            String resultado = dado.toUpperCase();
            System.out.println("Processando: " + resultado);
        } catch (IllegalArgumentException e) {
            System.err.println("Erro ao processar: " + e.getMessage());
        }
    }
    
    private void validarDado(String dado) {
        if (dado == null) {
            throw new IllegalArgumentException("Dado não pode ser nulo");
        }
        if (dado.trim().isEmpty()) {
            throw new IllegalArgumentException("Dado não pode ser vazio");
        }
    }
}
