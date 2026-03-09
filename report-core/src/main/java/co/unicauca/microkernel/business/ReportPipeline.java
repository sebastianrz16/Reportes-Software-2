package co.unicauca.microkernel.business;

import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.PipelineStage;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el pipeline de procesamiento de reportes.
 * Encadena múltiples etapas (PipelineStage) y pasa el resultado
 * de cada una como entrada a la siguiente.
 *
 * @author microkernel
 */
public class ReportPipeline {

    private final List<PipelineStage> stages;

    public ReportPipeline() {
        this.stages = new ArrayList<>();
    }

    /**
     * Agrega una etapa al final del pipeline.
     *
     * @param stage La etapa a agregar.
     * @return El mismo pipeline (para encadenamiento fluido).
     */
    public ReportPipeline addStage(PipelineStage stage) {
        stages.add(stage);
        return this;
    }

    /**
     * Ejecuta todas las etapas del pipeline en orden.
     * El resultado de cada etapa es la entrada de la siguiente.
     *
     * @param appointments Lista de citas a procesar.
     * @return Resultado final del pipeline.
     */
    public String execute(List<Appointment> appointments) {
        String result = "";
        for (PipelineStage stage : stages) {
            result = stage.process(appointments, result);
        }
        return result;
    }
}
