package co.unicauca.microkernel.business.pipeline;

import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.IReportPlugin;
import co.unicauca.microkernel.common.PipelineStage;
import co.unicauca.microkernel.plugin.manager.ReportPluginManager;
import java.util.List;
/**
 * Etapa final del pipeline que invoca el plugin correspondiente
 * (html, json) para generar el reporte con los datos ya transformados.
 */
public class PluginStage implements PipelineStage {

    private final String format;

    /**
     * Constructor que recibe el formato del reporte a generar.
     *
     * @param format Formato del plugin: "html" o "json".
     */
    public PluginStage(String format) {
        this.format = format;
    }

    @Override
    public String process(List<Appointment> appointments, String input) {
        IReportPlugin plugin = ReportPluginManager.getInstance().getReportPlugin(format);
        if (plugin == null) {
            throw new IllegalStateException(
                    "PluginStage: no se encontró plugin para el formato: " + format);
        }
        return plugin.generateReport(appointments);
    }
}
