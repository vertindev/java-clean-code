/**
 * Validador de CPF com sinalização clara de erros.
 */
public class ValidadorCPF {
    
    public ResultadoValidacao validar(String cpf) {
        if (cpf == null) {
            return ResultadoValidacao.invalido("CPF não pode ser nulo");
        }
        
        if (cpf.trim().isEmpty()) {
            return ResultadoValidacao.invalido("CPF não pode ser vazio");
        }
        
        String cpfLimpo = cpf.replaceAll("\\D", "");
        
        if (cpfLimpo.length() != 11) {
            return ResultadoValidacao.invalido(
                String.format("CPF deve ter 11 dígitos. Fornecido: %d", cpfLimpo.length())
            );
        }
        
        // Aqui viria a validação dos dígitos verificadores
        // Por ora, retornamos válido se tiver 11 dígitos
        return ResultadoValidacao.valido();
    }
}
