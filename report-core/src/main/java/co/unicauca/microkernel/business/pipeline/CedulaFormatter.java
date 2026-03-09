package co.unicauca.microkernel.business.pipeline;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.PipelineStage;
import java.util.List;
/**
 * Etapa del pipeline que formatea la cédula (identificación) de cada cita.
 * Convierte un número como 1002985158 en 1.002.985.158 añadiendo puntos
 * cada tres dígitos desde la derecha.
 */
public class CedulaFormatter implements PipelineStage {
    @Override
    public String process(List<Appointment> appointments, String input) {
        for (Appointment a : appointments) {
            String cedula = a.getIdentification();
            String formatted = formatCedula(cedula);
            a.setIdentification(formatted);
        }
        return input;
    }

    /**
     * Agrega puntos de separación de miles a la cédula.
     *
     * @param cedula Número de cédula como cadena de texto.
     * @return Cédula formateada con puntos (ej: 1.002.985.158).
     */
    private String formatCedula(String cedula) {
        // Solo formatear si es numérico
        if (cedula == null || !cedula.matches("\\d+")) {
            return cedula;
        }
        StringBuilder sb = new StringBuilder();
        int length = cedula.length();
        int remainder = length % 3;
        for (int i = 0; i < length; i++) {
            if (i > 0 && (i - remainder) % 3 == 0) {
                sb.append('.');
            }
            sb.append(cedula.charAt(i));
        }
        return sb.toString();
    }
}
