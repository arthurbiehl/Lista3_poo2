
package gerenciamentorestaurante;

public class GerenciamentoRestaurante {

    public static void main(String[] args) {
          Prato p1 = new Prato("Pizza", 90);
        Prato p2 = new Prato("Refrigerante", 10);

        Mesas m1 = new Mesas(6);

        Pedidos ped1 = new Pedidos(p1, m1);
        Pedidos ped2 = new Pedidos(p2, m1);

        double total = ped1.getTotal() + ped2.getTotal();

        System.out.println("Mesa " + m1.getNumero() + " pediu:");
        System.out.println(p1.getNome() + " - R$" + p1.getPreco());
        System.out.println(p2.getNome() + " - R$" + p2.getPreco());
        System.out.println("Total: R$" + total);
    }
    }
    

