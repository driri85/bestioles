package org.sebsy.bestioles.service;

import org.sebsy.bestioles.model.Person;
import org.sebsy.bestioles.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PersonService {

    private final PersonRepository persons;

    public PersonService(PersonRepository persons) {
        this.persons = persons;
    }

    public PersonDto trouver(Integer id) {
        return PersonDto.of(charger(id));
    }

    @Transactional
    public PersonDto modifier(Integer id, PersonForm form) {
        Person person = charger(id);
        person.modifier(form.firstname(), form.lastname(), form.age());
        return PersonDto.of(person); // pas de save : dirty checking
    }

    private Person charger(Integer id) {
        return persons.findById(id).orElseThrow(() -> new PersonNotFoundException(id));
    }
}
