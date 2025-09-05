
package gerenciamentofuncionarios;

public class GerenciamentoFuncionarios {

    public static void main(String[] args) {
         Funcionarios f1 = new Funcionarios("Renata", 2500);
        Funcionarios f2 = new Funcionarios("Clayton", 3000);
        Funcionarios f3 = new Funcionarios("Leticia", 2000);

        Departamentos d1 = new Departamentos("TI");
        Projetos p1 = new Projetos("Sistema Interno");

        double media = (f1.getSalario() + f2.getSalario() + f3.getSalario()) / 3;
        System.out.println("Média salarial do departamento " + d1.getNome() + ": " + media);

        System.out.println(f1.getNome() + " está no projeto " + p1.getNome());
    }
    }
    

