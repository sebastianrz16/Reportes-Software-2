/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.app;

import co.unicauca.microkernel.business.AppointmentService;
import co.unicauca.microkernel.business.ReportPipeline;
import co.unicauca.microkernel.business.pipeline.CedulaFormatter;
import co.unicauca.microkernel.business.pipeline.PluginStage;
import co.unicauca.microkernel.business.pipeline.TransformCamelCaseDoctorStage;
import co.unicauca.microkernel.business.pipeline.TransformCamelCaseNameStage;
import co.unicauca.microkernel.business.pipeline.TransformDateStage;
import co.unicauca.microkernel.business.pipeline.ValidationStage;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.plugin.manager.ReportPluginManager;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author jpuen
 */
public class Application {

    public static void main(String[] args) {
        String basePath = getBaseFilePath();
        try {
            ReportPluginManager.init(basePath);

            // Pipeline para reporte HTML
            List<Appointment> appointments = new AppointmentService().getAll();
            System.out.println("=== Reporte HTML (con Pipeline) ===");
            ReportPipeline htmlPipeline = new ReportPipeline()
                    .addStage(new ValidationStage())
                    .addStage(new CedulaFormatter())
                    .addStage(new TransformCamelCaseNameStage())
                    .addStage(new TransformCamelCaseDoctorStage())
                    .addStage(new TransformDateStage())
                    .addStage(new PluginStage("html"));
            System.out.println(htmlPipeline.execute(appointments));

            // Pipeline para reporte JSON (lista fresca para no re-transformar)
            List<Appointment> appointments2 = new AppointmentService().getAll();
            System.out.println("\n=== Reporte JSON (con Pipeline) ===");
            ReportPipeline jsonPipeline = new ReportPipeline()
                    .addStage(new ValidationStage())
                    .addStage(new CedulaFormatter())
                    .addStage(new TransformCamelCaseNameStage())
                    .addStage(new TransformCamelCaseDoctorStage())
                    .addStage(new TransformDateStage())
                    .addStage(new PluginStage("json"));
            System.out.println(jsonPipeline.execute(appointments2));

        } catch (Exception ex) {
            Logger.getLogger("Application").log(Level.SEVERE, "Error al ejecutar la aplicación", ex);
        }
    }

    private static String getBaseFilePath() {
        try {
            String path = Application.class.getProtectionDomain().getCodeSource().getLocation().getPath();
            path = URLDecoder.decode(path, "UTF-8");
            File pathFile = new File(path);
            if (pathFile.isFile()) {
                path = pathFile.getParent();
                if (!path.endsWith(File.separator)) {
                    path += File.separator;
                }
            }
            return path;
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(Application.class.getName()).log(Level.SEVERE, "Error en la ruta", ex);
            return null;
        }
    }
}
