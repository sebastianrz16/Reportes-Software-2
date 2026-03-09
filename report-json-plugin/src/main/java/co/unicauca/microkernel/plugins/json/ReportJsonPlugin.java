/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.plugins.json;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.IReportPlugin;
import java.util.List;
/**
 *
 * @author jpuen
 */
public class ReportJsonPlugin implements IReportPlugin {
    @Override
    public String generateReport(List<Appointment> data) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < data.size(); i++) {
            Appointment a = data.get(i);
            sb.append("  {\n");
            sb.append("    \"ID\": \"").append(a.getId()).append("\",\n");
            sb.append("    \"Fecha de agendamiento\": \"").append(a.getScheduledDate()).append("\",\n");
            sb.append("    \"Nombre del solicitante\": \"").append(a.getPatientName()).append("\",\n");
            sb.append("    \"Identificacion\": \"").append(a.getIdentification()).append("\",\n");
            sb.append("    \"Doctor encargado\": \"").append(a.getDoctorName()).append("\"\n");
            sb.append("  }");
            if (i < data.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}
