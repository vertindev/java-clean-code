/**
 * Controlador: Orquestra as três camadas.
 * Coordena modelo, serviço e interface.
 */
public class ControleBancario {
    private final ServicoBancario servico;
    private final InterfaceUsuario interfaceUsuario;
    
    public ControleBancario(ServicoBancario servico, InterfaceUsuario interfaceUsuario) {
        this.servico = servico;
        this.interfaceUsuario = interfaceUsuario;
    }
    
    public void criarConta(String titular, double saldoInicial) {
        try {
            servico.criarConta(titular, saldoInicial);
            interfaceUsuario.exibirMensagem("Conta criada com sucesso para " + titular);
        } catch (IllegalArgumentException e) {
            interfaceUsuario.exibirErro(e.getMessage());
        }
    }
    
    public void transferir(String origem, String destino, double valor) {
        try {
            servico.transferir(origem, destino, valor);
            interfaceUsuario.exibirMensagem("Transferência realizada com sucesso.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            interfaceUsuario.exibirErro(e.getMessage());
        }
    }
}
