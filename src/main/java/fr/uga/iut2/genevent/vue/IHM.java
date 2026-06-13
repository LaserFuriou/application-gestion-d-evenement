package fr.uga.iut2.genevent.vue;

import fr.uga.iut2.genevent.modele.Evenement;
import fr.uga.iut2.genevent.modele.finance.CategorieFinance;
import fr.uga.iut2.genevent.modele.utilisateur.Utilisateur;

import java.time.LocalDate;
import java.util.Set;


public abstract class IHM {
    /**
     * Classe conteneur pour les informations saisies à propos d'un
     * {@link Utilisateur}.
     *
     * <ul>
     * <li>Tous les attributs sont `public` par commodité d'accès.</li>
     * <li>Tous les attributs sont `final` pour ne pas être modifiables.</li>
     * </ul>
     */
    public static class InfosUtilisateur {
        public final String nom;
        public final String prenom;
        public final String login;
        public final String motDePasse;
        public final String indice;

        public InfosUtilisateur(final String nom, final String prenom, final String login, final String motDePasse, final String indice) {
            this.nom = nom;
            this.prenom = prenom;
            this.login = login;
            this.motDePasse = motDePasse;
            this.indice = indice;
        }
    }

    /**
     * Classe conteneur pour les informations saisies pour un nouvel
     * {@link fr.uga.iut2.genevent.modele.Evenement}.
     *
     * <ul>
     * <li>Tous les attributs sont `public` par commodité d'accès.</li>
     * <li>Tous les attributs sont `final` pour ne pas être modifiables.</li>
     * </ul>
     */
    public static class InfosNouvelEvenement {
        public final String nom;
        public final LocalDate dateDebut;
        public final LocalDate dateFin;
        public final InfosUtilisateur admin;
        public final String typeEvenement;

        public InfosNouvelEvenement(final String nom, final LocalDate dateDebut, final LocalDate dateFin, final InfosUtilisateur admin, final String typeEvenement) {
            assert !dateDebut.isAfter(dateFin);
            this.nom = nom;
            this.dateDebut = dateDebut;
            this.dateFin = dateFin;
            this.admin = admin;
            this.typeEvenement = typeEvenement;
        }
    }

    public static class InfosDepense {
        public final CategorieFinance categorie;
        public final int montant;
        public Evenement evenement;

        public InfosDepense(final CategorieFinance categorie, final int montant, final Evenement evenement) {
            this.categorie = categorie;
            this.montant = montant;
            this.evenement = evenement;
        }
    }

    public static class InfosCredit {
        public final CategorieFinance categorie;
        public final int montant;
        public Evenement evenement;


        public InfosCredit(final CategorieFinance categorie, final int montant, final Evenement evenement) {
            this.categorie = categorie;
            this.montant = montant;
            this.evenement = evenement;
        }
    }

    /**
     * Rend actif l'interface Humain-machine.
     *
     * L'appel est bloquant : le contrôle est rendu à l'appelant une fois que
     * l'IHM est fermée.
     *
     */
    public abstract void demarrerInteraction();

    /**
     * Affiche un message d'information à l'attention de l'utilisa·teur/trice.
     *
     * @param msg Le message à afficher.
     *
     * @param succes true si le message informe d'une opération réussie, false
     *     sinon.
     */
    public abstract void informerUtilisateur(final String msg, final boolean succes);

    /**
     * Récupère les informations à propos d'un
     * {@link Utilisateur}.
     *
     */
    public abstract void saisirUtilisateur();

    /**
     * Récupère les informations nécessaires à la création d'un nouvel
     * {@link fr.uga.iut2.genevent.modele.Evenement}.
     *
     * @param nomsExistants L'ensemble des noms d'évenements qui ne sont plus
     *     disponibles.
     *
     */
    public abstract void saisirNouvelEvenement(final Set<String> nomsExistants);
}
