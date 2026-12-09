package org.sebsy.bestioles.demo;

import java.util.List;
import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Sex;
import org.sebsy.bestioles.model.Species;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.PersonRepository;
import org.sebsy.bestioles.repository.SpeciesRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("requetes")
public class DemoRequetes implements ApplicationRunner {

    private final SpeciesRepository speciesRepository;
    private final PersonRepository personRepository;
    private final AnimalRepository animalRepository;

    public DemoRequetes(
            SpeciesRepository speciesRepository, PersonRepository personRepository, AnimalRepository animalRepository) {
        this.speciesRepository = speciesRepository;
        this.personRepository = personRepository;
        this.animalRepository = animalRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        affiche("findFirstByCommonName(Chat)", speciesRepository.findFirstByCommonName("Chat"));
        affiche(
                "findByLatinNameContainingIgnoreCase(LUPUS)",
                speciesRepository.findByLatinNameContainingIgnoreCase("LUPUS"));

        affiche(
                "findByLastnameOrFirstname(Martin, Karim)",
                personRepository.findByLastnameOrFirstname("Martin", "Karim"));
        affiche("findByAgeGreaterThanEqual(30)", personRepository.findByAgeGreaterThanEqual(30));
        affiche(
                "findByActiveTrue()",
                personRepository.findByActiveTrue().stream()
                        .map(n -> n.getFirstname() + " " + n.getLastname())
                        .toList());

        Species chat = speciesRepository.findFirstByCommonName("Chat").orElseThrow();
        affiche("findBySpecies(" + chat + ")", animalRepository.findBySpecies(chat));
        affiche("findBySpeciesCommonName(Lapin)", animalRepository.findBySpeciesCommonName("Lapin"));
        affiche("findByColorIn([Roux, Gris])", animalRepository.findByColorIn(List.of("Roux", "Gris")));
        affiche("countBySex(F)", animalRepository.countBySex(Sex.F));

        affiche("findAllOrderByCommonName()", speciesRepository.findAllOrderByCommonName());
        affiche("findByCommonNameLike(C%)", speciesRepository.findByCommonNameLike("C%"));
        affiche("findByAgeBetweenOrderByAge(25, 40)", personRepository.findByAgeBetweenOrderByAge(25, 40));
        affiche("findByNameStartingWithNative(Ca)", animalRepository.findByNameStartingWithNative("Ca"));
        affiche(
                "findBySexAndSpeciesCommonNameAndColorIsNotNull(M, Chien)",
                animalRepository.findBySexAndSpeciesCommonNameAndColorIsNotNull(Sex.M, "Chien"));
        affiche("trouverMalesCouleurConnue(M, Chien)", animalRepository.trouverMalesCouleurConnue(Sex.M, "Chien"));

        affiche("findByLatinNameContainingIgnoreCase(%)", speciesRepository.findByLatinNameContainingIgnoreCase("%"));
        affiche("findByCommonNameLike(%)", speciesRepository.findByCommonNameLike("%"));

        Animal mia = animalRepository.findById(2).orElseThrow();
        affiche("findProprietairesDe(Mia)", personRepository.findProprietairesDe(mia));
        affiche("findSansProprietaire()", animalRepository.findSansProprietaire());
        affiche("aUnProprietaire(Mia)", animalRepository.aUnProprietaire(mia));
        affiche(
                "aUnProprietaire(Caramel)",
                animalRepository.aUnProprietaire(animalRepository.findById(3).orElseThrow()));
        affiche("compterParEspece()", animalRepository.compterParEspece());
        affiche("findByLastname(String lastName)", personRepository.findByLastname("Martin"));
    }

    private static void affiche(String appel, Object resultat) {
        System.out.println(">>> " + appel + " = " + resultat);
        System.out.println("---------------------------------------------------------------");
    }
}
