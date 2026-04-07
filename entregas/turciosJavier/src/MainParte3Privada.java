import parte3privada.ConsultaPrivada;
import parte3privada.MedicoPrivado;
import parte3privada.PacientePrivado;

public class MainParte3Privada {
    public static void main(String[] args) {
        PacientePrivado maria = new PacientePrivado("Maria P.", "12345678A", new String[]{"Ingreso inicial"});
        PacientePrivado copiaMaria = maria.crearPaciente(maria);

        MedicoPrivado juan = new MedicoPrivado("Juan G.", "Cardiologia", new String[]{"L-V 9-13"});
        MedicoPrivado copiaJuan = juan.mostrarMedico(juan);

        ConsultaPrivada c1 = new ConsultaPrivada(copiaMaria, copiaJuan, "01/04/2025 10:00", "Gripe", "Medicamento X");
        copiaMaria.agregarEntradaHistorial(c1.resumen());

        ConsultaPrivada c2 = new ConsultaPrivada();
        c2.crearConsulta(c1);
        ConsultaPrivada mostrada = c2.mostrarconsulta(c2);
        c2.editarConsulta(mostrada);

        System.out.println("Historial de Maria (inventado):");
        for (String item : maria.mostrarHistorial(copiaMaria)) {
            System.out.println(item);
        }

        maria.EliminarPaciente(copiaMaria);
        System.out.println("Historial tras eliminar paciente:");
        for (String item : maria.mostrarHistorial(copiaMaria)) {
            System.out.println(item);
        }
    }
}
