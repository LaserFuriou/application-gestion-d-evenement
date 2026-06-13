package fr.uga.iut2.genevent.modele.assets;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NourritureTest {

    @Test
    void creeRecette() {
        Nourriture nourriture = new Nourriture("Burger", 4);
        Recette recetteBurger = nourriture.creeRecette("Recette Burger");
        nourriture.setRecette(recetteBurger);
        assertEquals(recetteBurger, nourriture.getRecette());
    }
}