
package gerenciamentoestudante;

public class GerenciamentoEstudante {

    public static void main(String[] args) {
           Professores prof1 = new Professores("Eder");
        Disciplinas d1 = new Disciplinas("Informática", prof1);

        Estudantes e1 = new Estudantes("Flávia", 8.0, 9.5);
        Estudantes e2 = new Estudantes("Rafael", 8.0, 9.0);

        System.out.println("Disciplina: " + d1.getNome() + " - Professor: " + d1.getProfessor().getNome());
        System.out.println(e1.getNome() + " média: " + e1.calcularMedia());
        System.out.println(e2.getNome() + " média: " + e2.calcularMedia());
    }
    
}
