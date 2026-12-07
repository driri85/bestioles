package org.sebsy.bestioles.service;

public class AnimalAdopteException extends RuntimeException {

    public AnimalAdopteException(String nom) {
        super("Impossible de supprimer " + nom + " : cet animal a au moins un propriétaire");
    }
}
