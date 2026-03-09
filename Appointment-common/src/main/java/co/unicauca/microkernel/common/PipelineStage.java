package co.unicauca.microkernel.common;

import java.util.List;

/**
 * Interfaz que define una etapa dentro de un pipeline de procesamiento de
 * reportes.
 * Cada etapa recibe la lista de citas y el resultado acumulado de la etapa
 * anterior,
 * y produce una nueva cadena de texto como salida.
 *
 * @author microkernel
 */
public interface PipelineStage {

    /**
     * Procesa una etapa del pipeline.
     *
     * @param appointments Lista de citas médicas a procesar.
     * @param input        Resultado acumulado de la etapa anterior (puede ser vacío
     *                     en la primera etapa).
     * @return Resultado de esta etapa, que será la entrada de la siguiente.
     */
    String process(List<Appointment> appointments, String input);
}
