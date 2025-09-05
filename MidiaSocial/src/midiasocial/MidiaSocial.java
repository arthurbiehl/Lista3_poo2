
package midiasocial;

public class MidiaSocial {

    public static void main(String[] args) {
           Usuario u1 = new Usuario("Flávia");
        Usuario u2 = new Usuario("Rafael");

        Publicacao pub1 = new Publicacao("Meu primeiro post!", u1);
        Comentarios c1 = new Comentarios("Boa!", u2);

        System.out.println(pub1.getUsuario().getNome() + " publicou: " + pub1.getConteudo());
        System.out.println(c1.getUsuario().getNome() + " comentou: " + c1.getTexto());
    }
    }
    
