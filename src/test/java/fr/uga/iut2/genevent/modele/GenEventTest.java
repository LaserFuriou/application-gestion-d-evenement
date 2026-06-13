package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.exceptions.MembreExistantException;
import fr.uga.iut2.genevent.modele.exceptions.MembreNonExistantException;
import fr.uga.iut2.genevent.modele.finance.Revenue;
import fr.uga.iut2.genevent.modele.membres.Membre;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GenEventTest {

    private GenEvent event;
    private Membre membre1;
    private Membre membre2;

    @BeforeEach
    public void init(){
        event = new GenEvent();
        membre1 = new Membre("Lang", "Quentin", "monemail@email.com", "0102030405");
        membre2 = new Membre("Daniel", "Mathieu", "unemail@email.com", "0304050607");
    }

    @Test
    void ajouterMembreSeul() throws MembreExistantException {
        assertDoesNotThrow(() -> event.ajouterMembre(membre1));
    }

    @Test
    void ajouterDeuxMembreDiff() throws MembreExistantException {
        event.ajouterMembre(membre1);
        assertDoesNotThrow(() -> event.ajouterMembre(membre2));
    }

    @Test
    void ajouterDeuxMembrePareil() throws MembreExistantException {
        event.ajouterMembre(membre1);
        assertThrows(MembreExistantException.class, () -> {
            event.ajouterMembre(membre1);
        }, "Ce membre existe Déjà.");
    }

    @Test
    void supprimerMembreExistant() throws MembreExistantException, MembreNonExistantException{
        event.ajouterMembre(membre1);
        assertDoesNotThrow(() -> event.supprimerMembre(membre1));
    }

    @Test
    void supprimerMembreNonExistant() throws MembreExistantException, MembreNonExistantException {
        event.ajouterMembre(membre2);
        assertThrows(MembreNonExistantException.class, () -> {
            event.supprimerMembre(membre1);
            }, "Ce membre n'existe pas yahhhh");
    }

    @Test
    void supprimerMembreNonExistantAucunMembre() {
        assertThrows(MembreNonExistantException.class, () -> {
            event.supprimerMembre(membre1);
        }, "Ce membre n'existe pas");
    }

}