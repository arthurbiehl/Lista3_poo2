
package gerenciamentoestudante;

public class Disciplinas {
    private final String nome;
    private final Professores professor;

    public Disciplinas(String nome, Professores professor) {
        this.nome = nome;
        this.professor = professor;
    }

    public String getNome() {
        return nome;
    }

    public Professores getProfessor() {
        return professor;
    }
    
}
