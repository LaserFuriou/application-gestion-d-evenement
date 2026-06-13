package fr.uga.iut2.genevent.modele.utilisateur;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import fr.uga.iut2.genevent.modele.Evenement;
import org.apache.commons.validator.routines.EmailValidator;


public class Utilisateur implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private String login;
    private String nom;
    private String prenom;
    private String motDePasse;
    private String indice;
    //Vraiment utile ? -> 1 seul utilisateur sur toute l'app
    private final Map<String, Evenement> evenementsAdministres;  // association qualifiée par le nom

    public Utilisateur(String nom, String prenom, String login, String motDePasse, String indice) {
        setNom(nom);
        setPrenom(prenom);
        setLogin(login);
        setMotDePasse(motDePasse);
        setIndice(indice);
        this.evenementsAdministres = new HashMap<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getIndice() {
        return indice;
    }

    public void setIndice(String indice) {this.indice = indice;}

    private void setMotDePasse(String motDePasse){
        this.motDePasse = motDePasse;
    }

    public boolean verifieMotDePasse(String motDePasseEntre){
        return motDePasseEntre.equals(motDePasse);
    }

    public void ajouteEvenementAdministre(Evenement evt) {
        assert !this.evenementsAdministres.containsKey(evt.getNomEvenement());
        this.evenementsAdministres.put(evt.getNomEvenement(), evt);
    }

}
