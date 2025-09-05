
package reservaspassageiros;

public class Reservas {
     private final Passageiros passageiro;
    private final Voos voo;

    public Reservas(Passageiros passageiro, Voos voo) {
        this.passageiro = passageiro;
        this.voo = voo;
    }

    public Passageiros getPassageiro() {
        return passageiro;
    }

    public Voos getVoo() {
        return voo;
    }
}
