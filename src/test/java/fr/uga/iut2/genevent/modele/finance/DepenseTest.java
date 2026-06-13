package fr.uga.iut2.genevent.modele.finance;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class DepenseTest {

    @Test
    void testMontantNegatif() throws IllegalArgumentException {
        assertThrows(IllegalArgumentException.class, () -> {
            new Depense(-10, CategorieFinance.NOURRITURE);
        }, "Il n'est pas possible d'avoir un montant négatif.");

    }

}