package org.sebsy.bestioles.service;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Person;

import java.util.List;

public record PersonDto(Integer id, String firstname, String lastname, Integer age, List<String> animaux) {

    public PersonDto {
        animaux = List.copyOf(animaux);
    }

    public static PersonDto of(Person person) {
        return new PersonDto(person.getId(), person.getFirstname(), person.getLastname(), person.getAge(),
                person.getAnimals().stream().map(Animal::getName).sorted().toList());
    }
}
