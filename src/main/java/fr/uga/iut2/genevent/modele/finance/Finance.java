package fr.uga.iut2.genevent.modele.finance;


import java.io.Serializable;
import java.util.ArrayList;

/**
 * Classe qui gère les finances globale d'une association.
 */
public class Finance implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private ArrayList<Depense> depenses = new ArrayList<>();
    private ArrayList<Revenue> revenues = new ArrayList<>();

    public Finance(){}

    public ArrayList<Depense> getDepenses() {
        return depenses;
    }

    public ArrayList<Revenue> getRevenues() {
        return revenues;
    }

    public void ajouterDepense(Depense depense){
        depenses.add(depense);
    }

    public void ajouterRevenue(Revenue revenue){
        revenues.add(revenue);
    }

}
