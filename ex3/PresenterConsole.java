/**
 * Implementação de Presenter para exibição no console.
 */
public class PresenterConsole implements Presenter {
    
    @Override
    public void mostrarTotal(double total) {
        System.out.println("Total da compra: R$ " + String.format("%.2f", total));
    }
}
