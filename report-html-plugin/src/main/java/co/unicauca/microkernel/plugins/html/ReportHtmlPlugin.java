/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.plugins.html;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.IReportPlugin;
import java.util.List;
/**
 *
 * @author jpuen
 */
public class ReportHtmlPlugin implements IReportPlugin {
    @Override
    public String generateReport(List<Appointment> data) {
        StringBuilder sb = new StringBuilder();
        sb.append("<!DOCTYPE html>\n<html lang=\"es\">\n<head>\n");
        sb.append("    <title>Reporte de Citas</title>\n</head>\n<body>\n");
        sb.append("    <h1>Reporte de Citas Agendadas</h1>\n");
        sb.append("    <table border=\"1\">\n        <thead>\n            <tr>\n");
        sb.append("                <th>ID</th>\n");
        sb.append("                <th>Fecha de agendamiento</th>\n");
        sb.append("                <th>Nombre del solicitante</th>\n");
        sb.append("                <th>Identificacion</th>\n");
        sb.append("                <th>Doctor encargado</th>\n");
        sb.append("            </tr>\n        </thead>\n        <tbody>\n");
        for (Appointment a : data) {
            sb.append("            <tr>\n");
            sb.append("                <td>").append(a.getId()).append("</td>\n");
            sb.append("                <td>").append(a.getScheduledDate()).append("</td>\n");
            sb.append("                <td>").append(a.getPatientName()).append("</td>\n");
            sb.append("                <td>").append(a.getIdentification()).append("</td>\n");
            sb.append("                <td>").append(a.getDoctorName()).append("</td>\n");
            sb.append("            </tr>\n");
        }
        sb.append("        </tbody>\n    </table>\n</body>\n</html>");
        return sb.toString();
    }
}
