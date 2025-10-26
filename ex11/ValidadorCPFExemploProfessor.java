public class ValidadorCPFAntigo {
    public boolean validar(String cpf) {
        if (cpf.length() != 11) {
            return false;
        }
        return true;
    }
}
