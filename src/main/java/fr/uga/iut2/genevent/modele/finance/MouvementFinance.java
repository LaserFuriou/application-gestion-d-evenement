package fr.uga.iut2.genevent.modele.finance;

import java.time.LocalDate;

public interface MouvementFinance {
    float getMontant();
    void setMontant(float montant);

    CategorieFinance getCategorie();
    void setCategorie(CategorieFinance categorie);

    LocalDate getDate();
    void setDate(LocalDate date);
}
