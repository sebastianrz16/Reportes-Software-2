package co.unicauca.microkernel.business.pipeline;

import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.PipelineStage;
import java.util.List;

/**
 * Etapa del pipeline que genera el encabezado del reporte.
 * Ignora el input previo ya que siempre genera un encabezado fijo.
 *
 * @author microkernel
 */
public class HeaderStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        return input
                + "========================================\n"
                + "        REPORTE DE CITAS MÉDICAS        \n"
                + "   Total de citas: " + appointments.size() + "\n"
                + "========================================\n";
    }
}
