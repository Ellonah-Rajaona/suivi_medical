package com.suivimedical.model;
import java.time.LocalDate;

public class Traitement {
	private Integer id_traitement;
    private Integer id_soignant;
    private Integer id_patient;
    private String medicament;
    private String posologie;
    private LocalDate date_debut;
    private LocalDate date_fin;
    private String statut;
    
    public Traitement() {
    }
    
    public Traitement(Integer id_soignant, Integer id_patient,String medicament, String posologie,LocalDate date_debut, LocalDate date_fin,String statut) {

    	this.id_soignant = id_soignant;
    	this.id_patient = id_patient;
    	this.medicament = medicament;
    	this.posologie = posologie;
    	this.date_debut = date_debut;
    	this.date_fin = date_fin;
    	this.statut = statut;
    }

// Getters et Setters
    public Integer getId_traitement() {
    	return id_traitement;
    }

    public void setId_traitement(Integer id_traitement) {
    	this.id_traitement = id_traitement;
    }

    public Integer getId_soignant() {
    	return id_soignant;
    }

    public void setId_soignant(Integer id_soignant) {
    	this.id_soignant = id_soignant;
    }

    public Integer getId_patient() {
    	return id_patient;
    }

    public void setId_patient(Integer id_patient) {
    	this.id_patient = id_patient;
    }	

    public String getMedicament() {
    	return medicament;
    }

    public void setMedicament(String medicament) {
    	this.medicament = medicament;
    }

    public String getPosologie() {
    	return posologie;
    }

    public void setPosologie(String posologie) {
    	this.posologie = posologie;
    }

    public LocalDate getDate_debut() {
    	return date_debut;
    }

    public void setDate_debut(LocalDate date_debut) {
    	this.date_debut = date_debut;
    }

    public LocalDate getDate_fin() {
    	return date_fin;
    }

    public void setDate_fin(LocalDate date_fin) {
    	this.date_fin = date_fin;
    }

    public String getStatut() {
    	return statut;
    }

    public void setStatut(String statut) {
    	this.statut = statut;
    }
}
