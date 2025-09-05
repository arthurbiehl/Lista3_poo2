
package gerenciamentoclinica;

public class GerenciamentoClinica {

    public static void main(String[] args) {
         Medicos m1 = new Medicos("Dr. Flávia");
        Pacientes p1 = new Pacientes("Renata");

        Consultas c1 = new Consultas(m1, p1, "03/09/2025");

        System.out.println("Consulta marcada para: " + c1.getPaciente().getNome() + " com " + c1.getMedico().getNome() + " em " + c1.getData());
    }
    }
    
