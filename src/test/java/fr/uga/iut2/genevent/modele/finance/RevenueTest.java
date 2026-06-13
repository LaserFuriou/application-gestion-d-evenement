package fr.uga.iut2.genevent.modele.finance;

import fr.uga.iut2.genevent.modele.Evenement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RevenueTest {

    @Test
    void testMontantNegatif() throws IllegalArgumentException {
        assertThrows(IllegalArgumentException.class, () -> {
            new Revenue(-10, CategorieFinance.NOURRITURE);
        }, "Il n'est pas possible d'avoir un montant négatif.");

    }

}