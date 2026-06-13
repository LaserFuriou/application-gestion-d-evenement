package fr.uga.iut2.genevent.modele.stock;

import java.io.Serializable;

public class Item implements Serializable {
    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private String nom;
    private int quantite;

    public Item(String nom, int quantite){
        setNom(nom);
        setQuantite(quantite);
    }

    public String getNom() {
        return nom;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public void ajouterQuantite(int quantite){
        setQuantite(this.quantite + quantite);
    }

    @Override
    public String toString() {
        return nom + ", " + quantite;
    }
}
