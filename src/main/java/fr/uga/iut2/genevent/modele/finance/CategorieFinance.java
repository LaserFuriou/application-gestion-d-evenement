package fr.uga.iut2.genevent.modele.finance;

public enum CategorieFinance {
    NOURRITURE,
    BOISSON,
    AUTRE;


    @Override
    public String toString() {
        return this.name(); // ou une autre méthode qui retourne des valeurs uniques
    }
}
