
package bibliotecavirtual;

public class BibliotecaVirtual {

    public static void main(String[] args) {
        Livros l1 = new Livros("O Pequeno Príncipe");
        Autores a1 = new Autores("Saint-Exupéry");
        Usuarios u1 = new Usuarios("Flávia");

        Emprestimos e1 = new Emprestimos(l1, u1, 3);

        System.out.println(u1.getNome() + " pegou o livro: " + l1.getTitulo() + " de " + a1.getNome());
        System.out.println("Multa por atraso: R$" + e1.calcularMulta());
    }
    
}
