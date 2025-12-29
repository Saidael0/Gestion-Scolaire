package com.academic.gestionscolaire.entities;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "dossiers_administratifs")
public class DossierAdministratif {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numeroInscription;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreation;

    @OneToOne(mappedBy = "dossierAdministratif")
    private Eleve eleve;

    // Constructeurs
    public DossierAdministratif() {
        this.dateCreation = new Date();
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumeroInscription() { return numeroInscription; }
    public void setNumeroInscription(String numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    public Eleve getEleve() { return eleve; }
    public void setEleve(Eleve eleve) { this.eleve = eleve; }
}
