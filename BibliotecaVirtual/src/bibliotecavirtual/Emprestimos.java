
package bibliotecavirtual;

public class Emprestimos {
    private final Livros livro;
    private final Usuarios usuario;
    private final int diasAtraso;

    public Emprestimos(Livros livro, Usuarios usuario, int diasAtraso) {
        this.livro = livro;
        this.usuario = usuario;
        this.diasAtraso = diasAtraso;
    }

    public double calcularMulta() {
        return diasAtraso * 2.0;
    }

    public Livros getLivro() {
        return livro;
    }

    public Usuarios getUsuario() {
        return usuario;
    }
    
}
