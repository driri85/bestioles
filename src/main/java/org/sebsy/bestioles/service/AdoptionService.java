package org.sebsy.bestioles.service;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Person;
import org.sebsy.bestioles.notif.Notifier;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.PersonRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class AdoptionService {
    private static final DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final PersonRepository personRepository;
    private final AnimalRepository animalRepository;
    private final Notifier notifier;
    private final Clock clock;

    public AdoptionService(PersonRepository personRepository, AnimalRepository animalRepository,
                           Notifier notifier, Clock clock) {
        this.personRepository = personRepository;
        this.animalRepository = animalRepository;
        this.notifier = notifier;
        this.clock = clock;
    }

    /** Un cas d'usage = une transaction : pas de save, l'entité gérée est enregistrée au commit. */
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    @Transactional
    public void adopter(Integer personId, Integer animalId) {
        Person person = personRepository.findById(personId).orElseThrow();
        Animal animal = animalRepository.findById(animalId).orElseThrow();

        person.getAnimals().add(animal);

        String date = LocalDate.now(clock).format(format);
        notifier.send(person.getLogin(), "Adoption de " + animal.getName() + " confirmée le " + date);
    }
}
