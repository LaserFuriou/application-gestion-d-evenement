package fr.uga.iut2.genevent.modele.stock;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class Stock implements Serializable {
    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private ArrayList<Item> items;

    public Stock(){
        items = new ArrayList<>();
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public void addItem(Item item){
        items.add(item);
    }

    public void retirerItem(String nom){
        Iterator<Item> it = items.iterator();
        while (it.hasNext()){
            Item item = it.next();
            if (item.getNom().equals(nom)){
                it.remove();
            }
        }

    }
}
