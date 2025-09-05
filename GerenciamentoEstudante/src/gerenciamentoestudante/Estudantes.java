
package gerenciamentoestudante;

public class Estudantes {
    private final String nome;
    private final double nota1;
    private final double nota2;

    public Estudantes(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public String getNome() {
        return nome;
    }

    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }
}
    

