/**
 * Serviço de processamento com sinalização robusta de erros.
 */
public class Servico {
    
    public ResultadoProcessamento processar(String dado) {
        try {
            validarDado(dado);
            String resultado = dado.toUpperCase();
            System.out.println("Processando: " + resultado);
            return ResultadoProcessamento.sucesso(resultado);
        } catch (IllegalArgumentException e) {
            String erro = "Erro ao processar: " + e.getMessage();
            System.err.println(erro);
            return ResultadoProcessamento.erro(erro);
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
