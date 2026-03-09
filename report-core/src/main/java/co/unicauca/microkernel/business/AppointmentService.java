/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.business;
import co.unicauca.microkernel.common.Appointment;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author jpuen
 */
public class AppointmentService {
     public List<Appointment> getAll() {
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment("001", "2026-03-05", "Maria Lopez",   "1023456789", "Juan Perez"));
        appointments.add(new Appointment("002", "2026-03-06", "Carlos Ramirez","9876543210", "Ana Torres"));
        appointments.add(new Appointment("003", "2026-03-07", "Laura Gomez",   "1122334455", "Andres Castillo"));
        appointments.add(new Appointment("004", "2026-03-08", "Pedro Martinez","5566778899", "Sofia Herrera"));
        appointments.add(new Appointment("005", "2026-03-09", "Juliana Rios",  "2233445566", "Felipe Morales"));
        return appointments;
    }
}
