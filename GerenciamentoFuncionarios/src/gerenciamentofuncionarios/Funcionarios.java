
package gerenciamentofuncionarios;

public class Funcionarios {
     private final String nome;
    private final double salario;

    public Funcionarios(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }
    
}
