/**
 * Representa o resultado de uma operação de processamento.
 * Permite comunicação clara de sucesso ou falha.
 */
public class ResultadoProcessamento {
    private final boolean sucesso;
    private final String mensagem;
    private final String dadoProcessado;
    
    private ResultadoProcessamento(boolean sucesso, String mensagem, String dadoProcessado) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.dadoProcessado = dadoProcessado;
    }
    
    public static ResultadoProcessamento sucesso(String dadoProcessado) {
        return new ResultadoProcessamento(true, "Processamento realizado com sucesso", dadoProcessado);
    }
    
    public static ResultadoProcessamento erro(String mensagemErro) {
        return new ResultadoProcessamento(false, mensagemErro, null);
    }
    
    public boolean isSucesso() {
        return sucesso;
    }
    
    public boolean isErro() {
        return !sucesso;
    }
    
    public String getMensagem() {
        return mensagem;
    }
    
    public String getDadoProcessado() {
        return dadoProcessado;
    }
}
