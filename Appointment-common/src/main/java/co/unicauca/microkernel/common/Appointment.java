/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.common;

/**
 *
 * @author jpuen
 */
public class Appointment {
    private String id;
    private String scheduledDate;
    private String patientName;
    private String identification;
    private String doctorName;

    public Appointment(String id, String scheduledDate, String patientName,
            String identification, String doctorName) {
        this.id = id;
        this.scheduledDate = scheduledDate;
        this.patientName = patientName;
        this.identification = identification;
        this.doctorName = doctorName;
    }

    public String getId() {
        return id;
    }

    public String getScheduledDate() {
        return scheduledDate;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getIdentification() {
        return identification;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setScheduledDate(String scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setIdentification(String identification) {
        this.identification = identification;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }
}
