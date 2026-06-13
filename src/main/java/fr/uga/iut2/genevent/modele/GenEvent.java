package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.exceptions.MembreExistantException;
import fr.uga.iut2.genevent.modele.exceptions.MembreNonExistantException;
import fr.uga.iut2.genevent.modele.finance.Depense;
import fr.uga.iut2.genevent.modele.finance.Finance;
import fr.uga.iut2.genevent.modele.finance.Revenue;
import fr.uga.iut2.genevent.modele.membres.Membre;
import fr.uga.iut2.genevent.modele.stock.Stock;
import fr.uga.iut2.genevent.modele.utilisateur.Utilisateur;
import fr.uga.iut2.genevent.modele.vehicule.Vehicule;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class GenEvent implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private final Map<String, Utilisateur> utilisateurs;  // association qualifiée par l'email
    private final Map<String, Evenement> evenements;  // association qualifiée par le nom
    private final ArrayList<Vehicule> vehicules;
    private String nomAssociation;
    private String numSiret;
    private Finance finances;
    private Stock stock;
    private ArrayList<Membre> membres;

    public GenEvent() {
        this.utilisateurs = new HashMap<>();
        this.evenements = new HashMap<>();
        this.membres = new ArrayList<>();
        this.vehicules = new ArrayList<>();
    }

    // set utilisateur
    public boolean ajouteUtilisateur(String nom, String prenom, String login, String motDePasse, String indice) {
        if (this.utilisateurs.containsKey(login)) {
            return false;
        } else {
            this.utilisateurs.put(login, new Utilisateur(nom, prenom, login, motDePasse, indice));
            return true;
        }
    }

    public ArrayList<Vehicule> getVehicules() {
        return vehicules;
    }

    public void setVehicules(ArrayList<Vehicule> vehicules) {}

    public Map<String, Evenement> getEvenements() {
        return this.evenements;
    }

    public void nouvelEvenement(String nomEvenement, LocalDate dateDebut, LocalDate dateFin, String adminEmail, String typeEvenement) {
        assert !this.evenements.containsKey(nomEvenement);
        assert this.utilisateurs.containsKey(adminEmail);

        Membre admin;
        int i = 0;
        while ( i < membres.size() && membres.get(i).getEmail() != adminEmail){
            i++;
        }
        if (i == membres.size()){
            admin = membres.get(0);
        } else {
            admin = membres.get(i);
        }

        Evenement evt = Evenement.initialiseEvenement(this, nomEvenement, dateDebut, dateFin, admin, typeEvenement);
        this.evenements.put(nomEvenement, evt);
    }

    public void nouvelEvenement(String nomEvenement, LocalDate dateDebut, LocalDate dateFin, Membre admin) {
        assert !this.evenements.containsKey(nomEvenement);

        Evenement evt = Evenement.initialiseEvenement(this, nomEvenement, dateDebut, dateFin, admin);
        this.evenements.put(nomEvenement, evt);
    }

    public void setNomAssociation(String nomAssociation) {
        this.nomAssociation = nomAssociation;
    }

    public void setNumSiret(String numSiret) {
        this.numSiret = numSiret;
    }

    public Map<String, Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

    public String getNomAssociation() {
        return nomAssociation;
    }

    public String getNumSiret() {
        return numSiret;
    }

    public ArrayList<Membre> getMembres() {
        return membres;
    }

    public void ajouterVehicule(Vehicule vehicule){
        this.vehicules.add(vehicule);
    }

    /**
     * Vérifie si le membre existe déjà et l'ajoute à la liste des membres de l'association,
     * Un membre est identifié par son nom, son prenom ET son email.
     * Si le membre existe déjà lance une exception
     * @param membre
     * @throws MembreExistantException
     */
    public void ajouterMembre(Membre membre) throws MembreExistantException {
        int i = 0;
        while (i < membres.size() && !membres.get(i).getEmail().equals(membre.getEmail())){
            System.out.println(i);
            i++;
        }
        if (i==membres.size()){
            membres.add(membre);
        } else {
            throw new MembreExistantException("Ce membre existe déjà");
        }

    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public void setFinances(Finance finances) {
        this.finances = finances;
    }

    public Finance getFinances() {
        return finances;
    }

    public Stock getStock() {
        return stock;
    }

    /**
     * Vérifie si le membre existe dans la liste, alors le membre est supprimé de la liste.
     * Un membre est identifié par son nom, son prenom ET son email.
     * Si le membre existe déjà lance une exception
     * @param membre
     * @throws MembreNonExistantException
     */
    public void supprimerMembre(Membre membre) throws MembreNonExistantException {
        boolean aSupprime = false;
        int i = 0;
        while (i<membres.size() && (membres.get(i).compareTo(membre) != 0)) {
            i++;
        }
        if (i < membres.size() && membres.get(i).compareTo(membre) == 0) {
            aSupprime = true;
            membres.remove(membres.get(i));
        }
        if (!aSupprime){
            throw new MembreNonExistantException("Ce membre n'existe pas");
        }
    }

    public void ajouterDepense(Depense depense){
        if (this.finances == null) {
            throw new IllegalStateException("Finance non initialisée !");
        }
        this.finances.ajouterDepense(depense);
    }

    public void ajouterRevenue(Revenue revenue){
        if (this.finances == null) {
            throw new IllegalStateException("Finance non initialisée !");
        }
        this.finances.ajouterRevenue(revenue);
    }

    public boolean aUnUtilisateur(){
        if (utilisateurs.size() > 1){
            utilisateurs.clear();
        }
        return !utilisateurs.isEmpty();
    }
}
