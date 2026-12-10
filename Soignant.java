package com.suivimedical.model;

public class Soignant {
	private Integer id_soignant;
	private String  nom_soignant;
	private String prenom_soignant;
	private String email;
	private String mdp;
	private String role_soignant;
	private String specialite;
	private String telephone;
	
	public Soignant() {
		
	}
	
	public Soignant(String nom_soignant, String prenom_soignant,String email, String mdp, String role_soignant,String specialite, String telephone) {

		this.nom_soignant = nom_soignant;
		this.prenom_soignant = prenom_soignant;
		this.email = email;
		this.mdp = mdp;
		this.role_soignant = role_soignant;
		this.specialite = specialite;
		this.telephone = telephone;
	}
	public Integer getId_soignant() {
        return id_soignant;
    }

    public void setId_soignant(Integer id_soignant) {
        this.id_soignant = id_soignant;
    }

    public String getNom_soignant() {
        return nom_soignant;
    }

    public void setNom_soignant(String nom_soignant) {
        this.nom_soignant = nom_soignant;
    }

    public String getPrenom_soignant() {
        return prenom_soignant;
    }

    public void setPrenom_soignant(String prenom_soignant) {
        this.prenom_soignant = prenom_soignant;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMdp() {
        return mdp;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public String getRole_soignant() {
        return role_soignant;
    }

    public void setRole_soignant(String role_soignant) {
        this.role_soignant = role_soignant;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

}
