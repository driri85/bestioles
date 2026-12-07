package org.sebsy.bestioles.service;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Person;
import org.sebsy.bestioles.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class AdoptantService {

    private final PersonRepository persons;

    public AdoptantService(PersonRepository persons) {
        this.persons = persons;
    }

    public List<AnimalDto> animauxDe(String login) {
        Person person = persons.findByLogin(login)
                .orElseThrow(() -> new PersonNotFoundException(login));
        return person.getAnimals().stream()
                .sorted(Comparator.comparing(Animal::getName))
                .map(AnimalDto::of)
                .toList();
    }
}
