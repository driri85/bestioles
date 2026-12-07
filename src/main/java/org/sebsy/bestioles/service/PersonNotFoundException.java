package org.sebsy.bestioles.service;

public class PersonNotFoundException extends RuntimeException {

    public PersonNotFoundException(Integer id) {
        super("Aucune personne d'identifiant " + id);
    }
}
