package fr.uga.iut2.genevent.modele.assets;

import java.io.Serializable;

public abstract class Asset implements Serializable {
    //attribut
    private String nom;
    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation

    //constructeur
    public Asset(String nom) {
        this.setNom(nom);
    }

    //Accesseurs
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
}
