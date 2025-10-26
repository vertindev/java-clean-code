/**
 * Interface: Responsável por interação com o usuário.
 * Pode ser implementada de diferentes formas (console, GUI, API REST).
 */
public interface InterfaceUsuario {
    void exibirMensagem(String mensagem);
    void exibirErro(String erro);
}
