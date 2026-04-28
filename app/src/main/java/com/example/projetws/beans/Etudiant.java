/**
 * Classe de données représentant un Etudiant.
 * Utilisée pour le transport des données (DTO) et la conversion JSON.
 * 
 * @author Développeur Android
 */
package com.example.projetws.beans;

public class Etudiant {

    // Attributs privés pour l'encapsulation
    private int id;
    private String nom;
    private String prenom;
    private String ville;
    private String sexe;

    /**
     * Constructeur par défaut.
     * Requis pour la désérialisation Gson.
     */
    public Etudiant() {
    }

    /**
     * Constructeur complet.
     */
    public Etudiant(int id, String nom, String prenom, String ville, String sexe) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.ville = ville;
        this.sexe = sexe;
    }

    // Getters pour accéder aux données
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getVille() {
        return ville;
    }

    public String getSexe() {
        return sexe;
    }

    /**
     * Représentation textuelle de l'objet Etudiant.
     */
    @Override
    public String toString() {
        return "Nom: " + nom +
                ", Prénom: " + prenom +
                ", Ville: " + ville +
                ", Sexe: " + sexe;
    }
}
