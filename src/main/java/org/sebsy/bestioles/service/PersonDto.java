package org.sebsy.bestioles.service;

import java.util.List;
import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Person;

public record PersonDto(Integer id, String firstname, String lastname, Integer age, List<String> animaux) {

    public PersonDto {
        animaux = List.copyOf(animaux);
    }

    public static PersonDto of(Person person) {
        return new PersonDto(
                person.getId(),
                person.getFirstname(),
                person.getLastname(),
                person.getAge(),
                person.getAnimals().stream().map(Animal::getName).sorted().toList());
    }
}
