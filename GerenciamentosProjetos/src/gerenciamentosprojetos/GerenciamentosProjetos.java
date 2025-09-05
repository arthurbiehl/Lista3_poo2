
package gerenciamentosprojetos;

public class GerenciamentosProjetos {

    public static void main(String[] args) {
           Projetos p1 = new Projetos("App Mobile");
        Desenvolvedores d1 = new Desenvolvedores("Flávia");
        Desenvolvedores d2 = new Desenvolvedores("Rafael");

        Tarefas t1 = new Tarefas("Criar tela de login", d1);
        Tarefas t2 = new Tarefas("Banco de dados", d2);

        System.out.println("Projeto: " + p1.getNome());
        System.out.println("Tarefa: " + t1.getDescricao() + " - Dev: " + t1.getDev().getNome());
        System.out.println("Tarefa: " + t2.getDescricao() + " - Dev: " + t2.getDev().getNome());
    }
    
}
