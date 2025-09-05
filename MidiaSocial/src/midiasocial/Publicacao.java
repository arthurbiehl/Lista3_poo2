
package midiasocial;

public class Publicacao {
    private final String conteudo;
    private final Usuario usuario;

    public Publicacao(String conteudo, Usuario usuario) {
        this.conteudo = conteudo;
        this.usuario = usuario;
    }

    public String getConteudo() {
        return conteudo;
    }

    public Usuario getUsuario() {
        return usuario;
    }
    
}
