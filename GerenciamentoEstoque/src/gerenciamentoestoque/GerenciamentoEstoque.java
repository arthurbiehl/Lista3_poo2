
package gerenciamentoestoque;

public class GerenciamentoEstoque {

    public static void main(String[] args) {
 Produto p1 = new Produto("Camiseta", 3, 50.0);
        Produto p2 = new Produto("Calça", 10, 120.0);
        Produto p3 = new Produto("Tênis", 2, 250.0);

        Fornecedores f1 = new Fornecedores("Fornecedor A", "fornecedorA@email.com");

        Pedidos pedido1 = new Pedidos(p1, 20, f1);
        Pedidos pedido2 = new Pedidos(p3, 15, f1);

        System.out.println("Produtos com estoque baixo:");
        if (p1.getQuantidade() < 5) {
            System.out.println(p1.getNome() + " - Quantidade: " + p1.getQuantidade());
        }
        if (p2.getQuantidade() < 5) {
            System.out.println(p2.getNome() + " - Quantidade: " + p2.getQuantidade());
        }
        if (p3.getQuantidade() < 5) {
            System.out.println(p3.getNome() + " - Quantidade: " + p3.getQuantidade());
        }
    }
    }
    

