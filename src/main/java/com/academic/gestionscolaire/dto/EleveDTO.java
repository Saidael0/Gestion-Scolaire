package com.academic.gestionscolaire.dto;

public class EleveDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String filiereNom;
    private String filiereCode;
    private String numeroInscription;
    private int nombreCours;

    // Constructeur par défaut
    public EleveDTO() {}

    // Constructeur complet
    public EleveDTO(Long id, String nom, String prenom, String filiereNom,
                    String filiereCode, String numeroInscription, int nombreCours) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.filiereNom = filiereNom;
        this.filiereCode = filiereCode;
        this.numeroInscription = numeroInscription;
        this.nombreCours = nombreCours;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getFiliereNom() {
        return filiereNom;
    }

    public void setFiliereNom(String filiereNom) {
        this.filiereNom = filiereNom;
    }

    public String getFiliereCode() {
        return filiereCode;
    }

    public void setFiliereCode(String filiereCode) {
        this.filiereCode = filiereCode;
    }

    public String getNumeroInscription() {
        return numeroInscription;
    }

    public void setNumeroInscription(String numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

    public int getNombreCours() {
        return nombreCours;
    }

    public void setNombreCours(int nombreCours) {
        this.nombreCours = nombreCours;
    }

    @Override
    public String toString() {
        return "EleveDTO{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", filiereNom='" + filiereNom + '\'' +
                ", numeroInscription='" + numeroInscription + '\'' +
                '}';
    }
}