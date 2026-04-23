package domain;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Appointment implements Identifiable<Integer>, Serializable {
    private Integer id;
    private Integer patientId;
    private LocalDateTime dateOfAppointment;

    public Appointment(Integer id, Integer patientId, LocalDateTime dateOfAppointment) {
        this.id = id;
        this.patientId = patientId;
        this.dateOfAppointment = dateOfAppointment;
    }

    public Integer getPatientId() {
        return patientId;
    }

    public LocalDateTime getDateOfAppointment() {
        return dateOfAppointment;
    }

    @Override
    public Integer getId() {
        return id;
    }
    public void setId(Integer newID) {
        this.id = newID;
    }

    public void setPatientId(Integer newPatientId) {
        this.patientId = newPatientId;
    }

    public void setDateOfAppointment(LocalDateTime newDateOfAppointment) {
        this.dateOfAppointment = newDateOfAppointment;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return this.id + ", " + this.patientId + ", " + this.dateOfAppointment.format(formatter);
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.id);
    }

    @Override
    public boolean equals(Object potentialAppointment){
        if(this == potentialAppointment) return true;
        if(potentialAppointment == null || getClass() != potentialAppointment.getClass()) return false;
        Appointment validAppointment = (Appointment) potentialAppointment;
        if(this.id.equals(validAppointment.getId())){
            return true;
        }
        if(this.patientId.equals(validAppointment.getPatientId())){
            LocalDate thisDateOfAppointment = this.getDateOfAppointment().toLocalDate();
            LocalDate otherDateOfAppointment = validAppointment.getDateOfAppointment().toLocalDate();
            if(thisDateOfAppointment.equals(otherDateOfAppointment)){
                long thisTotalMinutes = this.getDateOfAppointment().getHour() * 60 + this.getDateOfAppointment().getMinute();
                long otherTotalMinutes = validAppointment.getDateOfAppointment().getHour() * 60 + validAppointment.getDateOfAppointment().getMinute();
                long timeDifference = Math.abs(thisTotalMinutes - otherTotalMinutes);
                return timeDifference <= 30;
            }
        }
        return false;
    }
}
