package org.sebsy.bestioles.demo;

import org.sebsy.bestioles.repository.*;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRequetes implements ApplicationRunner {

    private final SpeciesRepository speciesRepository;
    private final AnimalRepository animalRepository;
    private final PersonRepository personRepository;
    private final RoleRepository roleRepository;

    public DemoRequetes(SpeciesRepository speciesRepository, AnimalRepository animalRepository, PersonRepository personRepository, RoleRepository roleRepository) {
        this.speciesRepository = speciesRepository;
        this.animalRepository = animalRepository;
        this.personRepository = personRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // exemple:
        // >>> findFirstByCommonName(Chat) = Optional[Species[1, Chat]]
        System.out.println(">>> findFirstByCommonName(Chat)" + speciesRepository.findFirstByCommonName("Chat"));
        // animalRepository.findAll().forEach(System.out::println);

        /*
           | Repository | La question | Arguments |
           | ---------- | ----------- | --------- |
           | Species | la première espèce dont le nom commun vaut… | `Chat` |
           | Species | les espèces dont le nom latin contient…, sans tenir compte de la casse | `LUPUS` |
           | Person | les personnes dont le nom vaut… ou dont le prénom vaut… | `Martin`, `Karim` |
           | Person | les personnes d'au moins … ans | `30` |
           | Person | les personnes actives | |
           | Animal | les animaux d'une espèce, passée en objet | l'espèce `Chat` lue en base |
           | Animal | les animaux dont l'espèce a pour nom commun… | `Lapin` |
           | Animal | les animaux dont la couleur est dans une liste | `Roux`, `Gris` |
           | Animal | le nombre d'animaux d'un sexe | `F` |
         */
    }
}