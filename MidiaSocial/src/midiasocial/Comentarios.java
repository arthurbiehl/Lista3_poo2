
package midiasocial;

public class Comentarios {
      private final String texto;
    private final Usuario usuario;

    public Comentarios(String texto, Usuario usuario) {
        this.texto = texto;
        this.usuario = usuario;
    }

    public String getTexto() {
        return texto;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}
