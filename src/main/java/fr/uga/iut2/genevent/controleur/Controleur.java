package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.finance.Depense;
import fr.uga.iut2.genevent.modele.finance.Revenue;
import fr.uga.iut2.genevent.vue.CLI;
import fr.uga.iut2.genevent.vue.IHM;
import fr.uga.iut2.genevent.vue.JavaFXGUI;


public class Controleur {

    private final GenEvent genevent;
    private final IHM ihm;

    public Controleur(GenEvent genevent) {
        this.genevent = genevent;

        // choisir la classe CLI ou JavaFXGUI
        //this.ihm = new CLI(this);
        this.ihm = new JavaFXGUI(this);
    }

    public void demarrer() {
        this.ihm.demarrerInteraction();
    }

    public void saisirUtilisateur() {
        this.ihm.saisirUtilisateur();
    }

    public GenEvent getGenevent() {
        return genevent;
    }

    public void creerUtilisateur(IHM.InfosUtilisateur infos) {
        boolean nouvelUtilisateur = this.genevent.ajouteUtilisateur(
                infos.nom,
                infos.prenom,
                infos.login,
                infos.motDePasse,
                infos.indice
        );
        if (nouvelUtilisateur) {
            this.ihm.informerUtilisateur(
                    "Nouvel·le utilisa·teur/trice : " + infos.prenom + " " + infos.nom + " <" + infos.login + ">",
                    true
            );
        } else {
            this.ihm.informerUtilisateur(
                    "L'utilisa·teur/trice " + infos.login + " est déjà connu·e de GenEvent.",
                    false
            );
        }
    }

    public void saisirEvenement() {
        this.ihm.saisirNouvelEvenement(this.genevent.getEvenements().keySet());
    }

    public void creerEvenement(IHM.InfosNouvelEvenement infos) {
        // création d'un Utilisateur si nécessaire
        boolean nouvelUtilisateur = this.genevent.ajouteUtilisateur(
                infos.admin.nom,
                infos.admin.prenom,
                infos.admin.login,
                infos.admin.motDePasse,
                infos.admin.indice
        );
        if (nouvelUtilisateur) {
            this.ihm.informerUtilisateur("Nouvel·le utilisa·teur/trice : " + infos.admin.prenom + " " + infos.admin.nom + " <" + infos.admin.login + ">",
                    true
            );
        }

        this.genevent.nouvelEvenement(
                infos.nom,
                infos.dateDebut,
                infos.dateFin,
                infos.typeEvenement,
                infos.admin.login
        );
        this.ihm.informerUtilisateur(
                "Nouvel évènement : " + infos.nom + ", administré par " + infos.admin.login,
                true
        );
    }

    public void creerCredit(IHM.InfosCredit infos) {
        if (infos.evenement != null) {
            this.genevent.ajouterRevenue( new Revenue(
                    infos.montant,
                    infos.categorie,
                    infos.evenement
            ));
        } else {
            this.genevent.ajouterRevenue( new Revenue(
                    infos.montant,
                    infos.categorie
            ));}

        this.ihm.informerUtilisateur(
                "Nouveau crédit : " + infos.categorie + ", montant de  " + infos.montant,
                true
        );
    }

    public void creerDepense(IHM.InfosDepense infos) {
        if (infos.evenement != null) {
            this.genevent.ajouterDepense( new Depense(
                    infos.montant,
                    infos.categorie,
                    infos.evenement
            ));
        } else {
            this.genevent.ajouterDepense( new Depense(
                    infos.montant,
                    infos.categorie
            ));}

        this.ihm.informerUtilisateur(
                "Nouvelle dépense : " + infos.categorie + ", montant de  " + infos.montant,
                true
        );
    }
}
