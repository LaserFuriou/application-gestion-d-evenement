package fr.uga.iut2.genevent.modele.assets;

import fr.uga.iut2.genevent.modele.stock.Item;

import java.io.Serializable;
import java.util.ArrayList;

public class Recette implements Serializable {
    //attributs
    private String nom;
    private ArrayList<Item> ingredients;
    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation


    //constructeur
    public Recette(String nom) {
        this.setNom(nom);
        setIngredients(new ArrayList<>());
    }

    //accesseurs
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public ArrayList<Item> getIngredients() {
        return ingredients;
    }
    public void setIngredients(ArrayList<Item> ingredients) {
        this.ingredients = ingredients;
    }

    //méthode
    public void setIngredient(Item ingredient) {
        ingredients.add(ingredient);
    }
}
