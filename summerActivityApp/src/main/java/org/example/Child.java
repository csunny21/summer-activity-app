package org.example;

import java.time.LocalDate;

public class Child {

    // attributes
    private String name;
    private LocalDate dateOfBirth;
    private String emergencyContact;
    private String medicalNotes;


    //constructor
    public Child(String nameData,
                 LocalDate dateOfBirthData,
                 String emergencyContactData,
                 String medicalNotesData) {
                this.name = nameData;
                this.dateOfBirth = dateOfBirthData;
                this.emergencyContact = emergencyContactData;
                this.medicalNotes = medicalNotesData;
    }

    // getter/setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public String getMedicalNotes() {
        return medicalNotes;
    }

    public void setMedicalNotes(String medicalNotes) {
        this.medicalNotes = medicalNotes;
    }
}
