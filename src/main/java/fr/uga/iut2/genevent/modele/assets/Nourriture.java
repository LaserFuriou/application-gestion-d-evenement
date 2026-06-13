package fr.uga.iut2.genevent.modele.assets;

import java.io.Serializable;

public class Nourriture extends Asset implements Serializable {
    //attributs
    private int quantite;
    private Recette recette;
    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation

    //constructeur
    public Nourriture(String nom, int quantite) {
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

    public Recette getRecette() {
        return recette;
    }

    public void setRecette(Recette recette) {
        this.recette = recette;
    }

    //méthode
    public Recette creeRecette(String nomRecette){
        return recette = new Recette(nomRecette);
    }
}
