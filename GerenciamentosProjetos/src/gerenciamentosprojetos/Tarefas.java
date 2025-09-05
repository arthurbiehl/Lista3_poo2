
package gerenciamentosprojetos;

public class Tarefas {
    private final String descricao;
    private final Desenvolvedores dev;

    public Tarefas(String descricao, Desenvolvedores dev) {
        this.descricao = descricao;
        this.dev = dev;
    }

    public String getDescricao() {
        return descricao;
    }

    public Desenvolvedores getDev() {
        return dev;
    }
    
}
