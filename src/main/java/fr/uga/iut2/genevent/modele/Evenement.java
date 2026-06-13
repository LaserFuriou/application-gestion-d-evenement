package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.assets.*;
import fr.uga.iut2.genevent.modele.membres.Membre;
import fr.uga.iut2.genevent.modele.vehicule.Vehicule;

import fr.uga.iut2.genevent.modele.assets.*;
import fr.uga.iut2.genevent.modele.utilisateur.Utilisateur;
import fr.uga.iut2.genevent.modele.membres.Membre;
import fr.uga.iut2.genevent.modele.vehicule.Vehicule;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class Evenement implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private final GenEvent genevent;
    private String nomEvenement;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Membre administrateur;  // association qualifiée par l'email
    //attributs non présent par défault
    private String typeEvenement;
    private ArrayList<Membre> staff;
    private ArrayList<Vehicule> vehicules;
    private ArrayList<Asset> assets;

    public Evenement(GenEvent genevent, String nom, LocalDate dateDebut, LocalDate dateFin) {
        this.genevent = genevent;
        this.nomEvenement = nom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.administrateur = genevent.getMembres().get(0);

    }

    public Evenement(GenEvent genevent, String nom, String typeEvenement, LocalDate dateDebut, LocalDate dateFin) {
        this.genevent = genevent;
        this.nomEvenement = nom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.administrateur = genevent.getMembres().get(0);
        this.typeEvenement = typeEvenement;

    }

    public Evenement(GenEvent genevent, String nom, String typeEvenement, LocalDate dateDebut, LocalDate dateFin, Membre administrateur) {
        this.genevent = genevent;
        this.nomEvenement = nom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.administrateur = genevent.getMembres().get(0);
        this.typeEvenement = typeEvenement;
        this.administrateur = administrateur;

    }

    public Evenement(GenEvent genevent, String nomEvenement) {
        this.genevent = genevent;
        this.nomEvenement = nomEvenement;
    }

    // Invariant de classe : !dateDebut.isAfter(dateFin)
    //     On utilise la négation ici pour exprimer (dateDebut <= dateFin), ce
    //     qui est équivalent à !(dateDebut > dateFin).

    public static Evenement initialiseEvenement(GenEvent genevent, String nomEvenement, LocalDate dateDebut, LocalDate dateFin, Membre admin, String typeEvenement) {
        Evenement evt = new Evenement(genevent, nomEvenement, dateDebut, dateFin, typeEvenement);
        evt.setAdministrateur(admin);
        return evt;
    }

    public static Evenement initialiseEvenement(GenEvent genevent, String nomEvenement, LocalDate dateDebut, LocalDate dateFin, Membre admin) {
        Evenement evt = new Evenement(genevent, nomEvenement, dateDebut, dateFin);
        evt.setAdministrateur(admin);
        return evt;
    }

    public Evenement(GenEvent genevent, String nomEvenement, LocalDate dateDebut, LocalDate dateFin, String typeEvenement) {
        assert !dateDebut.isAfter(dateFin);
        this.genevent = genevent;
        this.nomEvenement = nomEvenement;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.administrateur = genevent.getMembres().get(0);
        this.typeEvenement = typeEvenement;
        this.staff = new ArrayList<>();
        this.vehicules = new ArrayList<>();
        this.assets = new ArrayList<>();
    }

    //accesseurs
    public String getNomEvenement() {
        return this.nomEvenement;
    }

    private void setNomEvenement(String nomEvenement) {
        this.nomEvenement = nomEvenement;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    private void setDateDebut(LocalDate dateDebut) {
        assert !dateDebut.isAfter(this.dateFin);
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    private void setDateFin(LocalDate dateFin) {
        assert !this.dateDebut.isAfter(dateFin);
        this.dateFin = dateFin;
    }

    //méthodes
    public String getTypeEvenement() {
        return typeEvenement;
    }

    private void setTypeEvenement(String typeEvenement) {
        this.typeEvenement = typeEvenement;
    }

    public ArrayList<Membre> getStaff() {
        return staff;
    }

    public ArrayList<Vehicule> getVehicules() {
        return vehicules;
    }

    public ArrayList<Asset> getAssets() {
        return assets;
    }

    //méthodes

    public void setAdministrateur(Membre admin) {
        this.administrateur = admin;
    }

    public Membre getAdministrateur() {
        return administrateur;
    }

    public void choixNomEvenement(String nomEvenement) {
        setNomEvenement(nomEvenement);
    }

    public void choixDateDebut(LocalDate dateDebut) {
        setDateDebut(dateDebut);
    }

    public void choixDateFin(LocalDate dateFin) {
        setDateFin(dateFin);
    }

    public void choixTypeEvenement(String typeEvenement) {
        setTypeEvenement(typeEvenement);
    }

    public void choixStaff(Membre membre) {
        staff.add(membre);
    }

    public void choixVehicules(Vehicule vehicule) {
        vehicules.add(vehicule);
    }

    public void choixAsset(Asset asset) {
        assets.add(asset);
    }

    public Lieu creerLieu(String nom, String adresse) {
        return new Lieu(nom, adresse);
    }
    public Nourriture creerNourriture(String nom, int quantite) {
        return new Nourriture(nom, quantite);
    }
    public Autre creerAutre(String nom, int quantite) {
        return new Autre(nom, quantite);
    }

    public void retirerStaff(Membre membreRetirer) {
        for (int i = 0; i < staff.size();i++ ) {
            if (membreRetirer == staff.get(i)) {
                staff.remove(i);
            }
        }
    }

    public void retirerVehicule(Vehicule vehiculeRetirer) {
        for (int i = 0; i < vehicules.size();i++ ) {
            if (vehiculeRetirer == vehicules.get(i)) {
                vehicules.remove(i);
            }
        }
    }

    public void retirerAsset(Asset assetRetirer) {
        for (int i = 0; i < assets.size();i++ ) {
            if (assetRetirer == assets.get(i)) {
                assets.remove(i);
            }
        }
    }

    @Override
    public String toString() {
        return this.nomEvenement + " (" + this.dateDebut + ")";
    }
}
