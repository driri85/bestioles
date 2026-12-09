package org.sebsy.bestioles.demo;

import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.RoleRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("transactions")
public class DemoTransactions implements ApplicationRunner {

    private final RoleRepository roles;
    private final AnimalRepository animaux;
    private final ExperiencesTransactions experiences;

    public DemoTransactions(RoleRepository roles, AnimalRepository animaux, ExperiencesTransactions experiences) {
        this.roles = roles;
        this.animaux = animaux;
        this.experiences = experiences;
    }

    @Override
    public void run(ApplicationArguments args) {
        compte("avant tout");

        executer(
                "deleteByLabel(ROLE_ADMIN) direct, sans transaction",
                () -> System.out.println("  lignes supprimées : " + roles.deleteByLabel("ROLE_ADMIN")));
        executer("retirerEmployePuisEchouer()", experiences::retirerEmployePuisEchouer);
        executer("retirerUserPuisPlanter()", experiences::retirerUserPuisPlanter);
        executer("nettoyer()", experiences::nettoyer);

        executer(
                "recolorer(Tigré, Rayé) depuis le runner",
                () -> System.out.println("  lignes modifiées : " + animaux.recolorer("Tigré", "Rayé")));
        executer(
                "rayerLesTigres() transactionnelle",
                () -> System.out.println("  lignes modifiées : " + experiences.rayerLesTigres()));
    }

    @FunctionalInterface
    private interface Operation {
        void run() throws ControleException;
    }

    private void executer(String nom, Operation operation) {
        System.out.println(">>> " + nom);
        try {
            operation.run();
        } catch (Exception e) {
            System.out.println("  exception " + e.getClass().getSimpleName() + " : " + e.getMessage());
        }
        compte("après " + nom);
    }

    private void compte(String moment) {
        System.out.println("=== count " + roles.count() + " (" + moment + ") " + roles.findAll());
    }
}
