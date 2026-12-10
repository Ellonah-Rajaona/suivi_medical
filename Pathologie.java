package com.suivimedical.model;

public class Pathologie {
	private Integer id_pathologie;
    private String nom_patho;
    private String desc_patho;

    // Constructeur vide
    public Pathologie() {
    }
    public Pathologie(String nom_patho, String desc_patho) {
        this.nom_patho = nom_patho;
        this.desc_patho = desc_patho;
    }

    // Getters et Setters
    public Integer getId_pathologie() {
        return id_pathologie;
    }

    public void setId_pathologie(Integer id_pathologie) {
        this.id_pathologie = id_pathologie;
    }

    public String getNom_patho() {
        return nom_patho;
    }

    public void setNom_patho(String nom_patho) {
        this.nom_patho = nom_patho;
    }

    public String getDesc_patho() {
        return desc_patho;
    }

    public void setDesc_patho(String desc_patho) {
        this.desc_patho = desc_patho;
    }

}
