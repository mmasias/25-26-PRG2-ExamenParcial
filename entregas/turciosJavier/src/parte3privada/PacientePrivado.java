package parte3privada;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PacientePrivado {
    private String nombre;
    private String dni;
    private final List<String> historial;

    public PacientePrivado(String nombre, String dni, String[] historial) {
        this.nombre = nombre;
        this.dni = dni;
        this.historial = new ArrayList<>();
        if (historial != null) {
            this.historial.addAll(Arrays.asList(historial));
        }
    }

    public PacientePrivado() {
        this("SIN_NOMBRE", "SIN_DNI", new String[0]);
    }

    public PacientePrivado(PacientePrivado paciente) {
        this(paciente.nombre, paciente.dni, paciente.historial.toArray(new String[0]));
    }

    public PacientePrivado mostrarPaciente(PacientePrivado paciente) {
        return new PacientePrivado(paciente);
    }

    public void EditarPaciente(PacientePrivado paciente) {
        this.nombre = paciente.nombre;
        this.dni = paciente.dni;
        this.historial.clear();
        this.historial.addAll(paciente.historial);
    }

    public void EliminarPaciente(PacientePrivado paciente) {
        paciente.nombre = "PACIENTE_ELIMINADO";
        paciente.dni = "00000000X";
        paciente.historial.clear();
        paciente.historial.add("Registro eliminado");
    }

    public PacientePrivado crearPaciente(PacientePrivado paciente) {
        return new PacientePrivado(paciente);
    }

    public void CrearPaciente(PacientePrivado paciente) {
        this.nombre = paciente.nombre;
        this.dni = paciente.dni;
        this.historial.clear();
        this.historial.addAll(paciente.historial);
    }

    public String[] mostrarHistorial(PacientePrivado paciente) {
        return paciente.historial.toArray(new String[0]);
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public void agregarEntradaHistorial(String entrada) {
        if (entrada != null && !entrada.isBlank()) {
            historial.add(entrada);
        }
    }
}
