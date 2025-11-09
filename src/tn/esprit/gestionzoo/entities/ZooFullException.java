package tn.esprit.gestionzoo.entities;

public class ZooFullException extends Exception {
    public ZooFullException() {
        System.out.println("Le zoo est plein, impossible d’ajouter un nouvel animal.");
    }
}
