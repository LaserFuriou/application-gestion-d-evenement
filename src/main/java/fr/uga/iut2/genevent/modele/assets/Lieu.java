package fr.uga.iut2.genevent.modele.assets;

import java.io.Serializable;

public class Lieu extends Asset implements Serializable {
    //attribut
    private String adresse;
    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation

    //constructeur
    public Lieu(String nom, String adresse) {
        super(nom);
        this.setAdresse(adresse);
    }

    //accesseurs
    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
}
