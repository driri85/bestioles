package org.sebsy.bestioles.service;

public class EspeceInconnueException extends RuntimeException {

    public EspeceInconnueException(Integer id) {
        super("Aucune espèce d'identifiant " + id);
    }
}
