/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.business;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.IReportPlugin;
import co.unicauca.microkernel.plugin.manager.ReportPluginManager;
import java.util.List;
/**
 *
 * @author jpuen
 */
public class ReportService {
     private AppointmentService appointmentService;

    public ReportService() {
        this.appointmentService = new AppointmentService();
    }

    public String generateHtmlReport() {
        List<Appointment> appointments = appointmentService.getAll();
        IReportPlugin plugin = ReportPluginManager.getInstance().getReportPlugin("html");
        return plugin.generateReport(appointments);
    }

    public String generateJsonReport() {
        List<Appointment> appointments = appointmentService.getAll();
        IReportPlugin plugin = ReportPluginManager.getInstance().getReportPlugin("json");
        return plugin.generateReport(appointments);
    }
}
