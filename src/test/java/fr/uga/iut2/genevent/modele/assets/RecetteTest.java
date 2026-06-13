package fr.uga.iut2.genevent.modele.assets;

import fr.uga.iut2.genevent.modele.stock.Item;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecetteTest {

    @Test
    void setIngredient() {
        Item banane =  new Item("Banane", 2);
        Recette recetteCrepe = new Recette("Crêpe banane Nutella");
        recetteCrepe.setIngredient(banane);
        assertEquals(banane, recetteCrepe.getIngredients().get(0));
    }
}