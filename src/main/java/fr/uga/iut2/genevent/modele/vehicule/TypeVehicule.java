package fr.uga.iut2.genevent.modele.vehicule;

import java.io.Serializable;

/**
 * Énumération contenant tous les types de véhicules qu’il est possible de créer.
 */
public enum TypeVehicule implements Serializable {
    VOITURE,
    VAN,
    SUV,
    CAMION,
    PICKUP
}
