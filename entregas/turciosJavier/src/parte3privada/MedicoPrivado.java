package parte3privada;

import java.util.Arrays;

public class MedicoPrivado {
    private String nombre;
    private String especialidad;
    private String[] horarios;

    public MedicoPrivado(String nombre, String especialidad, String[] horarios) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.horarios = horarios == null ? new String[0] : Arrays.copyOf(horarios, horarios.length);
    }

    public MedicoPrivado() {
        this("SIN_NOMBRE", "SIN_ESPECIALIDAD", new String[0]);
    }

    public MedicoPrivado(MedicoPrivado medico) {
        this(medico.nombre, medico.especialidad, medico.horarios);
    }

    public void crearMedico(MedicoPrivado medico) {
        this.nombre = medico.nombre;
        this.especialidad = medico.especialidad;
        this.horarios = Arrays.copyOf(medico.horarios, medico.horarios.length);
    }

    public void editarMedico(MedicoPrivado medico) {
        crearMedico(medico);
    }

    public MedicoPrivado mostrarMedico(MedicoPrivado medico) {
        return new MedicoPrivado(medico);
    }

    public void eliminarMedico(MedicoPrivado medico) {
        medico.nombre = "MEDICO_ELIMINADO";
        medico.especialidad = "NINGUNA";
        medico.horarios = new String[]{"SIN_HORARIO"};
    }

    public String[] mostrarHorario(MedicoPrivado medico) {
        return Arrays.copyOf(medico.horarios, medico.horarios.length);
    }

    public String getNombre() {
        return nombre;
    }
}
