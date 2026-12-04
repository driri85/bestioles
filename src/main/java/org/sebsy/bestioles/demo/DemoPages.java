package org.sebsy.bestioles.demo;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Person;
import org.sebsy.bestioles.model.Sex;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.PersonRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Banc d'essai de la pagination (Page, Slice, Sort, Pageable).
 * <p>
 * Avant chaque appel, une ligne repère ">>> étape N · appel" est affichée. Les lignes
 * "Hibernate:" situées entre deux repères sont donc celles de l'appel nommé par le
 * premier repère. Les résultats sont affichés APRÈS l'appel et ne contiennent jamais
 * "Hibernate:" ; aucune association lazy n'est parcourue (Animal.toString() affiche
 * "<lazy>"), donc l'affichage ne déclenche aucune requête supplémentaire.
 * <p>
 * Lancement : --spring.profiles.active=pages
 */
@Component
@Profile("pages")
public class DemoPages implements ApplicationRunner {

    private final AnimalRepository animalRepository;
    private final PersonRepository personRepository;
    private int etape = 0;

    public DemoPages(AnimalRepository animalRepository, PersonRepository personRepository) {
        this.animalRepository = animalRepository;
        this.personRepository = personRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        // Personnes de moins de 40 ans, page 0, 2 par page, triées par prénom
        repere("findByAgeLessThan(40, PageRequest.of(0, 2, Sort.by(firstname)))");
        Page<Person> personnes = personRepository.findByAgeLessThan(40, PageRequest.of(0, 2, Sort.by("firstname")));
        System.out.println("    contenu=" + personnes.getContent().stream()
                .map(p -> p.getFirstname() + " " + p.getLastname() + " (" + p.getAge() + ")").toList()
                + " · pages=" + personnes.getTotalPages()
                + " · total=" + personnes.getTotalElements());
        System.out.println("---------------------------------------------------------------");

        // Moins de 60 ans, page 0, 10 par page
        repere("findByAgeLessThan(60, PageRequest.of(0, 10))");
        Page<Person> moinsDe60 = personRepository.findByAgeLessThan(60, PageRequest.of(0, 10));
        System.out.println("    contenu=" + moinsDe60.getContent().stream()
                .map(p -> p.getFirstname() + " " + p.getLastname() + " (" + p.getAge() + ")").toList()
                + " · pages=" + moinsDe60.getTotalPages()
                + " · total=" + moinsDe60.getTotalElements());
        System.out.println("---------------------------------------------------------------");

        // Animaux par pages de 2, triés par nom : page 1 (la deuxième), via findAll(Pageable) hérité
        repere("animalRepository.findAll(PageRequest.of(1, 2, Sort.by(name)))");
        affiche(animalRepository.findAll(PageRequest.of(1, 2, Sort.by("name"))));

        // Les chats, page 0, 2 éléments, en Slice
        repere("findBySpeciesCommonName(Chat, PageRequest.of(0, 2)) — Slice");
        Slice<Animal> chats = animalRepository.findBySpeciesCommonName("Chat", PageRequest.of(0, 2));
        System.out.println("    contenu=" + chats.getContent().stream().map(Animal::getName).toList()
                + " · hasNext=" + chats.hasNext());
        System.out.println("---------------------------------------------------------------");

        // Les lapins (version List du TP 05) : nom de chaque animal et nom commun de son espèce
        repere("findBySpeciesCommonName(Lapin) puis animal.getSpecies().getCommonName()");
        List<Animal> lapins = animalRepository.findBySpeciesCommonName("Lapin");
        System.out.println("    lapins lus : " + lapins.size());
        try {
            for (Animal a : lapins) {
                System.out.println("    " + a.getName() + " -> " + a.getSpecies().getCommonName());
            }
        } catch (Exception e) {
            System.out.println("    exception : " + e.getClass().getName() + " : " + e.getMessage());
        }
        System.out.println("---------------------------------------------------------------");

        // Les mâles avec leur espèce chargée par @EntityGraph : une seule requête attendue
        repere("findBySex(M) — @EntityGraph(species)");
        List<Animal> males = animalRepository.findBySex(Sex.M);
        try {
            for (Animal a : males) {
                System.out.println("    " + a.getName() + " -> " + a.getSpecies().getCommonName());
            }
        } catch (Exception e) {
            System.out.println("    exception : " + e.getClass().getName() + " : " + e.getMessage());
        }
        System.out.println("---------------------------------------------------------------");

        System.out.println(">>> fin");
    }

    private void repere(String appel) {
        System.out.println(">>> étape " + (++etape) + " · " + appel);
    }

    private static void affiche(Slice<Animal> s) {
        String noms = s.getContent().stream().map(Animal::getName).toList().toString();
        String total = s instanceof Page<?> p
                ? " · total=" + p.getTotalElements() + " · pages=" + p.getTotalPages()
                : "";
        System.out.println("    page " + s.getNumber() + " · taille=" + s.getSize()
                + " · lignes=" + s.getNumberOfElements() + total
                + " · suivante=" + s.hasNext() + " · " + noms);
        System.out.println("---------------------------------------------------------------");
    }

    private static void affiche(List<Animal> l) {
        System.out.println("    " + l.size() + " lignes · " + l.stream().map(Animal::getName).toList());
        System.out.println("---------------------------------------------------------------");
    }
}
