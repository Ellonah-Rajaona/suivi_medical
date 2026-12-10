package com.suivimedical.model;
import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Relevemesure {
	private Integer id_mesure;
    private Integer id_patient;
    private LocalDateTime date_mesure;
    private BigDecimal glycemie;
    private Integer tension_systolique;
    private Integer tension_diastolique;
    private BigDecimal poids;
    private String observations;
    
    public Relevemesure() {
    }
    public Relevemesure(Integer id_patient, LocalDateTime date_mesure,BigDecimal glycemie, Integer tension_systolique,Integer tension_diastolique, BigDecimal poids,String observations) {

    	this.id_patient = id_patient;
    	this.date_mesure = date_mesure;
    	this.glycemie = glycemie;
    	this.tension_systolique = tension_systolique;
    	this.tension_diastolique = tension_diastolique;
    	this.poids = poids;
    	this.observations = observations;
    }
    public Integer getId_mesure() {
    	return id_mesure;
    }

    public void setId_mesure(Integer id_mesure) {
    	this.id_mesure = id_mesure;
    }

    public Integer getId_patient() {
    	return id_patient;
    }

    public void setId_patient(Integer id_patient) {
    	this.id_patient = id_patient;
    }

    public LocalDateTime getDate_mesure() {
    	return date_mesure;
    }

    public void setDate_mesure(LocalDateTime date_mesure) {
    	this.date_mesure = date_mesure;
    }

    public BigDecimal getGlycemie() {
    	return glycemie;
    }

    public void setGlycemie(BigDecimal glycemie) {
    	this.glycemie = glycemie;
    }

    public Integer getTension_systolique() {
    	return tension_systolique;
    }

    public void setTension_systolique(Integer tension_systolique) {
    	this.tension_systolique = tension_systolique;
    }

public Integer getTension_diastolique() {
    return tension_diastolique;
	}

	public void setTension_diastolique(Integer tension_diastolique) {
		this.tension_diastolique = tension_diastolique;
	}

	public BigDecimal getPoids() {
		return poids;
	}

	public void setPoids(BigDecimal poids) {
		this.poids = poids;
	}

	public String getObservations() {
		return observations;
	}

	public void setObservations(String observations) {
		this.observations = observations;
	}


}
