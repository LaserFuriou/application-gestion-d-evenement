package fr.uga.iut2.genevent.modele.vehicule;

import fr.uga.iut2.genevent.modele.Evenement;

import java.io.Serializable;
import java.util.ArrayList;

public class Vehicule implements Serializable {

    private static final long serialVersionUID = 1L;
    private String libelle;
    private TypeVehicule type;
    private ArrayList<Evenement> evenements = new ArrayList<>();

    public Vehicule(String libelle, TypeVehicule type){
        setLibelle(libelle);
        setType(type);
    }

    public Vehicule(TypeVehicule type){
        setType(type);
    }

    public String getLibelle() {
        return libelle;
    }

    public TypeVehicule getType() {
        return type;
    }

    public ArrayList<Evenement> getEvenements() {
        return evenements;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public void setType(TypeVehicule type) {
        this.type = type;
    }

    public void ajouterEvenement(Evenement evenement) {
        this.evenements.add(evenement);
    }

    public void ajouterLibelle(String libelle) {
        setLibelle(libelle);
    }

    public void ajouterType(TypeVehicule type){
        setType(type);
    }

}
