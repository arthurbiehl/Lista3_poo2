
package reservaspassageiros;

public class Voos {
     private final String destino;
    private int lugares;

    public Voos(String destino, int lugares) {
        this.destino = destino;
        this.lugares = lugares;
    }

    public String getDestino() {
        return destino;
    }

    public int getLugares() {
        return lugares;
    }

    public void reservarLugar() {
        if (lugares > 0) {
            lugares--;
            System.out.println("Reserva confirmada!");
        } else {
            System.out.println("Voo lotado!");
        }
    }
}
