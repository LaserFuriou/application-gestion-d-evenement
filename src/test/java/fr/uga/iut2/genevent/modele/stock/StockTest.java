package fr.uga.iut2.genevent.modele.stock;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StockTest {

    @Test
    void addItem() {
        //vérification que l'item est ajouté au stock
        Stock stock = new Stock();
        Item item = new Item("Banane", 2);
        stock.addItem(item);
        assertEquals(item.getNom(), stock.getItems().get(0).getNom());
        assertEquals(item.getQuantite(), stock.getItems().get(0).getQuantite());

        //ajout de la quantite à l'item existant
        Item item1 = new Item("Banane", 3);
        stock.addItem(item1);
        assertEquals(item.getQuantite() + item1.getQuantite(), stock.getItems().get(0).getQuantite());
    }
}