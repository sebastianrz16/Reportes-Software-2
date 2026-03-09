package co.unicauca.microkernel.business.pipeline;

import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.PipelineStage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Etapa del pipeline que genera el pie de página del reporte,
 * incluyendo la fecha y hora de generación.
 *
 * @author microkernel
 */
public class FooterStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return input
                + "========================================\n"
                + "  Generado el: " + timestamp + "\n"
                + "========================================\n";
    }
}
