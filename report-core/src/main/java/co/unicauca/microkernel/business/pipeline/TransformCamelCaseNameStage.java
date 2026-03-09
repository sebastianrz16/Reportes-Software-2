package co.unicauca.microkernel.business.pipeline;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.PipelineStage;
import java.util.List;
/**
 * Etapa del pipeline que transforma el nombre del paciente a CamelCase,
 * es decir, con la inicial de cada palabra en mayúscula.
 */
public class TransformCamelCaseNameStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        for (Appointment a : appointments) {
            a.setPatientName(toCamelCase(a.getPatientName()));
        }
        return input;
    }

    /**
     * Convierte una cadena a CamelCase (inicial de cada palabra en mayúscula).
     *
     * @param text Texto a transformar.
     * @return Texto en CamelCase.
     */
    private String toCamelCase(String text) {
        if (text == null || text.isEmpty())
            return text;
        String[] words = text.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)));
                sb.append(word.substring(1).toLowerCase());
                sb.append(" ");
            }
        }
        return sb.toString().trim();
    }
}
