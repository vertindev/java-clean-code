/**
 * Representa o resultado de uma validação.
 * Inclui motivo da falha quando aplicável.
 */
public class ResultadoValidacao {
    private final boolean valido;
    private final String motivo;
    
    private ResultadoValidacao(boolean valido, String motivo) {
        this.valido = valido;
        this.motivo = motivo;
    }
    
    public static ResultadoValidacao valido() {
        return new ResultadoValidacao(true, null);
    }
    
    public static ResultadoValidacao invalido(String motivo) {
        return new ResultadoValidacao(false, motivo);
    }
    
    public boolean isValido() {
        return valido;
    }
    
    public String getMotivo() {
        return motivo;
    }
}
