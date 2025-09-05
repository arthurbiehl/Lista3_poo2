
package reservaspassageiros;

public class ReservasPassageiros {

    public static void main(String[] args) {
        Passageiros p1 = new Passageiros("Flávia");
        Voos v1 = new Voos("São Paulo", 2);

        v1.reservarLugar();
        Reservas r1 = new Reservas(p1, v1);

        System.out.println(p1.getNome() + " reservou passagem para " + r1.getVoo().getDestino());
    }
    }
