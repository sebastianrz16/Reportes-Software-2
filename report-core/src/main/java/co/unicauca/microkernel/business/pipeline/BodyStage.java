package co.unicauca.microkernel.business.pipeline;

import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.PipelineStage;
import java.util.List;

/**
 * Etapa del pipeline que genera el cuerpo del reporte,
 * listando todas las citas con sus datos principales.
 *
 * @author microkernel
 */
public class BodyStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        StringBuilder sb = new StringBuilder(input);
        for (Appointment a : appointments) {
            sb.append(String.format(
                    "  [%s] %s | Paciente: %-20s | Doctor: %-20s%n",
                    a.getId(),
                    a.getScheduledDate(),
                    a.getPatientName(),
                    a.getDoctorName()));
        }
        return sb.toString();
    }
}
