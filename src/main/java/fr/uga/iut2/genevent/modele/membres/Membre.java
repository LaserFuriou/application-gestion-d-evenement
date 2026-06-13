package fr.uga.iut2.genevent.modele.membres;

import fr.uga.iut2.genevent.modele.Evenement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class Membre implements Comparable<Membre>, Serializable {
    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation

    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private ArrayList<Evenement> evenements;

    public Membre(String nom, String prenom, String email, String telephone){
        setNom(nom);
        setPrenom(prenom);
        setEmail(email);
        setTelephone(telephone);
        evenements = new ArrayList<>();
    }

    public Membre(String nom, String prenom, String email){
        setNom(nom);
        setPrenom(prenom);
        setEmail(email);
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void addEvenement(Evenement evenement){
        this.evenements.add(evenement);
    }

    @Override
    public int compareTo(Membre autre) {
        if (autre == null) return 1;

        int nomComparison = this.nom.compareTo(autre.nom);
        if (nomComparison != 0) {
            return nomComparison;
        }
        int prenomComparison = this.prenom.compareTo(autre.prenom);
        if (prenomComparison != 0) {
            return prenomComparison;
        }
        return this.email.compareTo(autre.email);
    }

    @Override
    public String toString() {
        return "Membre{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                ", evenements=" + evenements +
                '}';
    }
}
