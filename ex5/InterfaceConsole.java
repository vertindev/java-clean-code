/**
 * Implementação da interface para console.
 */
public class InterfaceConsole implements InterfaceUsuario {
    
    @Override
    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }
    
    @Override
    public void exibirErro(String erro) {
        System.err.println("Erro: " + erro);
    }
}
