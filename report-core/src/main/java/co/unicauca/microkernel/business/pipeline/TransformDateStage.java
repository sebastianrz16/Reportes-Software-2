package co.unicauca.microkernel.business.pipeline;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.PipelineStage;
import java.util.List;
/**
 * Etapa del pipeline que transforma la fecha de agendamiento al formato
 * dd-mmm-aaaa usando abreviaturas de meses .
 */
public class TransformDateStage implements PipelineStage {

    private static final String[] MESES = {
            "ene", "feb", "mar", "abr", "may", "jun",
            "jul", "ago", "sep", "oct", "nov", "dic"
    };

    @Override
    public String process(List<Appointment> appointments, String input) {
        for (Appointment a : appointments) {
            a.setScheduledDate(formatDate(a.getScheduledDate()));
        }
        return input;
    }

    /**
     * Convierte una fecha de formato "yyyy-MM-dd" a "dd-mmm-yyyy".
     *
     * @param date Fecha en formato ISO (yyyy-MM-dd).
     * @return Fecha formateada (ej: "23-mar-2026").
     */
    private String formatDate(String date) {
        if (date == null || !date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return date;
        }
        String[] parts = date.split("-");
        int month = Integer.parseInt(parts[1]);
        if (month < 1 || month > 12)
            return date;
        return parts[2] + "-" + MESES[month - 1] + "-" + parts[0];
    }
}
