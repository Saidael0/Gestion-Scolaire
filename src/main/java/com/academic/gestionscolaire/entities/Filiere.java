package com.academic.gestionscolaire.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "filieres")
public class Filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String code;
    private String nom;

    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL)
    private Set<Eleve> eleves = new HashSet<>();

    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL)
    private Set<Cours> cours = new HashSet<>();

    // Constructeurs
    public Filiere() {}

    public Filiere(String code, String nom) {
        this.code = code;
        this.nom = nom;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Set<Eleve> getEleves() { return eleves; }
    public void setEleves(Set<Eleve> eleves) { this.eleves = eleves; }

    public Set<Cours> getCours() { return cours; }
    public void setCours(Set<Cours> cours) { this.cours = cours; }
}