package com.suivimedical.model;
import java.time.LocalDate;

public class PatientPatho {
	private Integer id_patient;
    private Integer id_pathologie;
    private LocalDate date_diagnostic;

    // Constructeur vide
    public PatientPatho() {
    }
    public PatientPatho(Integer id_patient, Integer id_pathologie,LocalDate date_diagnostic) {

    	this.id_patient = id_patient;
    	this.id_pathologie = id_pathologie;
    	this.date_diagnostic = date_diagnostic;
    }

// Getters et Setters
    public Integer getId_patient() {
    	return id_patient;
    }

    public void setId_patient(Integer id_patient) {
    	this.id_patient = id_patient;
    }

    public Integer getId_pathologie() {
    	return id_pathologie;
    }

    public void setId_pathologie(Integer id_pathologie) {
    	this.id_pathologie = id_pathologie;
    }

    public LocalDate getDate_diagnostic() {
    	return date_diagnostic;
    }

    public void setDate_diagnostic(LocalDate date_diagnostic) {
    	this.date_diagnostic = date_diagnostic;
    }

}
