package org.sebsy.bestioles.demo;

import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.RoleRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Profile("transactions")
public class ExperiencesTransactions {

    private final RoleRepository roleRepository;
    private final AnimalRepository animalRepository;

    public ExperiencesTransactions(RoleRepository roleRepository, AnimalRepository animalRepository) {
        this.roleRepository = roleRepository;
        this.animalRepository = animalRepository;
    }

    @Transactional(rollbackFor = Exception.class)
    public void retirerEmployePuisEchouer() throws ControleException {
        roleRepository.deleteByLabel("ROLE_EMPLOYE");
        throw new ControleException("contrôle échoué");
    }

    @Transactional
    public void retirerUserPuisPlanter() {
        roleRepository.deleteByLabel("ROLE_USER");
        throw new IllegalStateException("contrôle échoué");
    }

    public void nettoyer() {
        retirerAdmin();
    }

    @Transactional
    public void retirerAdmin() {
        roleRepository.deleteByLabel("ROLE_ADMIN");
    }

    @Transactional
    public int rayerLesTigres() {
        return animalRepository.recolorer("Tigré", "Rayé");
    }
}
