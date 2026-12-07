package org.sebsy.bestioles.rest;

import org.sebsy.bestioles.model.Animal;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

@Component
@RepositoryEventHandler
public class AnimalEvents {

    @HandleBeforeCreate
    public void verifierNom(Animal animal) {
        if (animal.getName() == null || animal.getName().isBlank()) {
            throw new IllegalArgumentException("Un animal a un nom");
        }
    }
}
