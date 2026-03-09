/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.common;
import java.util.List;
/**
 *
 * @author jpuen
 */
public interface IReportPlugin {
        String generateReport(List<Appointment> data);
}
