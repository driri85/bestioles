package org.sebsy.bestioles.repository;

public interface PersonRepositoryCustom {

    /** Passe à inactives les personnes actives sans aucun animal ; rend le nombre de lignes modifiées. */
    int desactiverSansAnimal();
}
