
package gerenciamentorestaurante;

public class Pedidos {
     private final Prato prato;
    private final Mesas mesa;

    public Pedidos(Prato prato, Mesas mesa) {
        this.prato = prato;
        this.mesa = mesa;
    }

    public double getTotal() {
        return prato.getPreco();
    }

    public Prato getPrato() {
        return prato;
    }

    public Mesas getMesa() {
        return mesa;
    }
    
}
