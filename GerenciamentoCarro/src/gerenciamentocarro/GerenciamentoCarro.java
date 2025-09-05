
package gerenciamentocarro;

public class GerenciamentoCarro {

    public static void main(String[] args) {
         Carros c1 = new Carros("HB20", 60000);
        Carros c2 = new Carros("Onix", 70000);
        Marcas m1 = new Marcas("Hyundai");
        Vendedores v1 = new Vendedores("Flávia");

        double mediaPreco = (c1.getPreco() + c2.getPreco()) / 2;

        System.out.println("Carros disponíveis:");
        System.out.println(c1.getModelo() + " - R$" + c1.getPreco());
        System.out.println(c2.getModelo() + " - R$" + c2.getPreco());
        System.out.println("Média de preços: " + mediaPreco);
        System.out.println("Vendedor responsável: " + v1.getNome());
    }
    
}
