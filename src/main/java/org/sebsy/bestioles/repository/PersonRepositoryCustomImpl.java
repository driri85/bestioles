package org.sebsy.bestioles.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

public class PersonRepositoryCustomImpl implements PersonRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public int desactiverSansAnimal() {
        return em.createQuery("UPDATE Person p SET p.active = false WHERE p.active = true AND p.animals IS EMPTY")
                .executeUpdate();
    }
}
