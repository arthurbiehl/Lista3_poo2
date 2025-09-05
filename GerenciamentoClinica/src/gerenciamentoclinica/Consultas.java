
package gerenciamentoclinica;

public class Consultas {
    private final Medicos medico;
    private final Pacientes paciente;
    private final String data;

    public Consultas(Medicos medico, Pacientes paciente, String data) {
        this.medico = medico;
        this.paciente = paciente;
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public Medicos getMedico() {
        return medico;
    }

    public Pacientes getPaciente() {
        return paciente;
    }
    
}
