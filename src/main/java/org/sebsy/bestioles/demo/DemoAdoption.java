package org.sebsy.bestioles.demo;

import org.sebsy.bestioles.model.NomComplet;
import org.sebsy.bestioles.model.Person;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.PersonRepository;
import org.sebsy.bestioles.service.AdoptionService;
import org.sebsy.bestioles.service.RefugeService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@Profile("adoption")
public class DemoAdoption implements ApplicationRunner {

    private final RefugeService refuge;
    private final AdoptionService adoption;
    private final PersonRepository personRepository;
    private final AnimalRepository animalRepository;

    public DemoAdoption(
            RefugeService refuge,
            AdoptionService adoption,
            PersonRepository personRepository,
            AnimalRepository animalRepository) {
        this.refuge = refuge;
        this.adoption = adoption;
        this.personRepository = personRepository;
        this.animalRepository = animalRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        System.out.println(">>> desactiverSansAnimal()");
        System.out.println(">>> personnes désactivées : " + refuge.desactiverSansAnimal());

        System.out.println(">>> prénoms des personnes actives");
        System.out.println(">>> "
                + personRepository.findByActiveTrue().stream()
                        .map(NomComplet::getFirstname)
                        .toList());

        System.out.println(">>> adopter(1, 3)");
        // hors requête web, personne n'est connecté : la démo agit comme un employé du refuge
        var contexte = SecurityContextHolder.createEmptyContext();
        contexte.setAuthentication(UsernamePasswordAuthenticationToken.authenticated(
                "demo", null, AuthorityUtils.createAuthorityList("ROLE_EMPLOYE")));
        SecurityContextHolder.setContext(contexte);
        try {
            adoption.adopter(1, 3);
        } finally {
            SecurityContextHolder.clearContext();
        }

        System.out.println(">>> propriétaires de l'animal 3");
        System.out.println(">>> "
                + animalRepository
                        .findById(3)
                        .map(a -> personRepository.findProprietairesDe(a).stream()
                                .map(Person::getFirstname)
                                .toList())
                        .orElseThrow());
    }
}
