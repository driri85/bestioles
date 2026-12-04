package org.sebsy.bestioles.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Person;
import org.sebsy.bestioles.notif.Notifier;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.PersonRepository;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AdoptionServiceTest {

    private final List<String> messages = new ArrayList<>();
    private final List<String> destinataires = new ArrayList<>();
    private final PersonRepository personRepository = mock(PersonRepository.class);
    private final AnimalRepository animalRepository = mock(AnimalRepository.class);
    private final Person person = new Person();
    private final Animal animal = new Animal();
    private AdoptionService service;

    @BeforeEach
    void setUp() {
        person.setId(1);
        person.setLogin("hlamarque");
        animal.setId(3);
        animal.setName("Caramel");
        when(personRepository.findById(1)).thenReturn(Optional.of(person));
        when(animalRepository.findById(3)).thenReturn(Optional.of(animal));

        Notifier notifier = (to, message) -> {
            destinataires.add(to);
            messages.add(message);
        };
        // 23:30 UTC le 31/12/2026 = 00:30 le 01/01/2027 à Paris
        Clock clock = Clock.fixed(Instant.parse("2026-12-31T23:30:00Z"), ZoneId.of("Europe/Paris"));
        service = new AdoptionService(personRepository, animalRepository, notifier, clock);
    }

    @Test
    void adopterAjouteLAnimalAuxAnimauxDeLaPersonneSansSave() {
        service.adopter(1, 3);

        assertTrue(person.getAnimals().contains(animal));
        verify(personRepository, never()).save(any());
    }

    @Test
    void adopterNotifieLeLoginAvecLaDateDeLHorloge() {
        service.adopter(1, 3);

        assertEquals(List.of("hlamarque"), destinataires);
        assertEquals(List.of("Adoption de Caramel confirmée le 01/01/2027"), messages);
    }
}
