package fr.uga.iut2.genevent.modele.finance;

import fr.uga.iut2.genevent.modele.Evenement;
import fr.uga.iut2.genevent.modele.GenEvent;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Classe qui gère les dépenses d'une association
 */
public class Depense implements Serializable, MouvementFinance {

    private float montant;
    private CategorieFinance categorie;
    private Evenement evenement;
    private LocalDate date;
    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation


    public Depense(float montant, CategorieFinance categorie){
        setMontant(montant);
        setCategorie(categorie);
        this.date = LocalDate.now();
    }

    public Depense(float montant, CategorieFinance categorie, Evenement evenement){
        setMontant(montant);
        setCategorie(categorie);
        setEvenement(evenement);
        this.date = evenement.getDateDebut();
    }

    public float getMontant() {
        return montant;
    }

    public CategorieFinance getCategorie() {
        return categorie;
    }

    public Evenement getEvenement() {
        return evenement;
    }

    public void setMontant(float montant) throws IllegalArgumentException{
        if (montant <= 0){
            throw new IllegalArgumentException("saisir un montant strictement positif.");
        }
        this.montant = montant;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setCategorie(CategorieFinance categorie) {
        this.categorie = categorie;
    }

    private void setEvenement(Evenement evenement) {
        this.evenement = evenement;
    }

    public void ajouterMontant(float montant){
        setMontant(montant);
    }

    public void ajouterCategorie(CategorieFinance categorie){
        setCategorie(categorie);
    }

    public void ajouterEvenement(Evenement evenement){
        setEvenement(evenement);
    }
}
