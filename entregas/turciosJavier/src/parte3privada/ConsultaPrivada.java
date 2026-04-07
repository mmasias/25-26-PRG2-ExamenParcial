package parte3privada;

public class ConsultaPrivada {
    private PacientePrivado paciente;
    private MedicoPrivado medico;
    private String fecha;
    private String diagnostico;
    private String tratamiento;

    public ConsultaPrivada(PacientePrivado paciente, MedicoPrivado medico, String fecha, String diagnostico, String tratamiento) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
    }

    public ConsultaPrivada() {
        this(null, null, "SIN_FECHA", "SIN_DIAGNOSTICO", "SIN_TRATAMIENTO");
    }

    public ConsultaPrivada(ConsultaPrivada consulta) {
        this(consulta.paciente, consulta.medico, consulta.fecha, consulta.diagnostico, consulta.tratamiento);
    }

    public void crearConsulta(ConsultaPrivada consulta) {
        this.paciente = consulta.paciente;
        this.medico = consulta.medico;
        this.fecha = consulta.fecha;
        this.diagnostico = consulta.diagnostico;
        this.tratamiento = consulta.tratamiento;
    }

    public void eliminarConsulta(ConsultaPrivada consulta) {
        consulta.fecha = "CONSULTA_ELIMINADA";
        consulta.diagnostico = "BORRADO";
        consulta.tratamiento = "BORRADO";
    }

    public ConsultaPrivada mostrarconsulta(ConsultaPrivada consulta) {
        return new ConsultaPrivada(consulta);
    }

    public void editarConsulta(ConsultaPrivada consulta) {
        crearConsulta(consulta);
    }

    public String resumen() {
        String nPaciente = paciente == null ? "SIN_PACIENTE" : paciente.getNombre();
        String nMedico = medico == null ? "SIN_MEDICO" : medico.getNombre();
        return nPaciente + " - Dr. " + nMedico + " - " + fecha + " - Diagnostico: " + diagnostico + " - Tratamiento: " + tratamiento;
    }

    public PacientePrivado getPaciente() {
        return paciente;
    }
}
