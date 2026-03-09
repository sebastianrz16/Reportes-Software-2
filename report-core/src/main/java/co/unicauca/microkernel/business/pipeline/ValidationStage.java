package co.unicauca.microkernel.business.pipeline;

import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.PipelineStage;
import java.util.List;

/**
 * Etapa de validación del pipeline.
 * Verifica que la lista de citas no esté vacía antes de continuar.
 * Si la lista está vacía, lanza una excepción en tiempo de ejecución.
 */
public class ValidationStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        if (appointments == null || appointments.isEmpty()) {
            throw new IllegalStateException(
                    "ValidationStage: la lista de citas está vacía. No se puede generar el reporte.");
        }
        System.out.println("ValidationStage: lista de citas validada correctamente ("
                + appointments.size() + " citas).");
        return input;
    }
}
