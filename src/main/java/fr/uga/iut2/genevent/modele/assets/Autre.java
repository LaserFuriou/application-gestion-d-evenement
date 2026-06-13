package fr.uga.iut2.genevent.modele.assets;

import java.io.Serializable;

public class Autre extends Asset implements Serializable {
    //attribut
    private int quantite;
    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation

    //constructeur
    public Autre(String nom, int quantite) {
        super(nom);
        this.setQuantite(quantite);
    }

    //accesseurs
    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}
