package com.suivimedical.model;
import java.time.LocalDate;

public class Patient {
	private Integer id_patient;
    private Integer id_soignant;
    private String nom_patient;
    private String prenom_patient;
    private LocalDate date_naiss;
    private String sexe;
    private String telephone;
    private String adresse;
    private LocalDate date_inscription;
    
    public Patient() {
    }


    public Patient(Integer id_soignant, String nom_patient,String prenom_patient, LocalDate date_naiss,String sexe, String telephone, String adresse,LocalDate date_inscription) {

    	this.id_soignant = id_soignant;
    	this.nom_patient = nom_patient;
    	this.prenom_patient = prenom_patient;
    	this.date_naiss = date_naiss;
    	this.sexe = sexe;
    	this.telephone = telephone;
    	this.adresse = adresse;
    	this.date_inscription = date_inscription;
    }

    public Integer getId_patient() {
    	return id_patient;
    }

    public void setId_patient(Integer id_patient) {
    	this.id_patient = id_patient;
    }

    public Integer getId_soignant() {
    	return id_soignant;
    }	

    public void setId_soignant(Integer id_soignant) {
    	this.id_soignant = id_soignant;
    }

    public String getNom_patient() {
    	return nom_patient;
    }

    public void setNom_patient(String nom_patient) {
    	this.nom_patient = nom_patient;
    }

    public String getPrenom_patient() {
    	return prenom_patient;
    }

    public void setPrenom_patient(String prenom_patient) {
    	this.prenom_patient = prenom_patient;
    }

    public LocalDate getDate_naiss() {
    	return date_naiss;
    }

    public void setDate_naiss(LocalDate date_naiss) {
    	this.date_naiss = date_naiss;
    }

    public String getSexe() {
    	return sexe;
    }

    public void setSexe(String sexe) {
    	this.sexe = sexe;
    }

    public String getTelephone() {
    	return telephone;
    }

    public void setTelephone(String telephone) {
    	this.telephone = telephone;
    }

    public String getAdresse() {
    	return adresse;
    }

    public void setAdresse(String adresse) {
    	this.adresse = adresse;
    }

    public LocalDate getDate_inscription() {
    	return date_inscription;
    }

    public void setDate_inscription(LocalDate date_inscription) {
    	this.date_inscription = date_inscription;
    }

}
