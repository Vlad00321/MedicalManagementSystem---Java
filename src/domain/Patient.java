package domain;

import java.io.Serializable;
import java.util.Objects;

public class Patient implements Identifiable<Integer>, Serializable {
    private Integer id;
    private String name;
    private String email;
    private String telephoneNumber;
    public Patient(Integer id, String name, String email, String telephoneNumber) {
        this.name = name;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
        this.id = id;
    }

    @Override
    public Integer getId() {
        return id;
    }
    @Override
    public void setId(Integer newID) {
        this.id = newID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    public String getTelephoneNumber() {
        return telephoneNumber;
    }
    @Override
    public boolean equals(Object potentialPatient) {
        if (this == potentialPatient) return true;
        if (potentialPatient == null || getClass() != potentialPatient.getClass()) return false;
        Patient validPatient = (Patient) potentialPatient;
        if(this.getId().equals(validPatient.getId())){
            System.out.println("This patient ID is already used!");
            return true;
        }
        if(this.getName().equals(validPatient.getName()) && this.getEmail().equals(validPatient.getEmail()) && this.getTelephoneNumber().equals(validPatient.getTelephoneNumber())){
            System.out.println("These patient credentials already exist!");
            return true;
        }
        return false;
    }
    @Override
    public String toString() {
        return this.id + ", " + this.name + ", " + this.email + ", " + this.telephoneNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }
}
