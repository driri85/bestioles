package org.sebsy.bestioles.service;

import org.sebsy.bestioles.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RefugeService {

    private final PersonRepository personRepository;

    public RefugeService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Transactional
    public int desactiverSansAnimal() {
        return personRepository.desactiverSansAnimal();
    }
}
