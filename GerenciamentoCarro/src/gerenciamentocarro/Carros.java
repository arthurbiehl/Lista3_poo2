
package gerenciamentocarro;

public class Carros {
     private final String modelo;
    private final double preco;

    public Carros(String modelo, double preco) {
        this.modelo = modelo;
        this.preco = preco;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPreco() {
        return preco;
    }
    
}
