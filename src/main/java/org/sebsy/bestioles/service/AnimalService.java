package org.sebsy.bestioles.service;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.SpeciesRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AnimalService {

    private final AnimalRepository animals;
    private final SpeciesRepository species;

    public AnimalService(AnimalRepository animals, SpeciesRepository species) {
        this.animals = animals;
        this.species = species;
    }

    public Page<AnimalDto> lister(Pageable pageable) {
        return animals.findAll(pageable).map(AnimalDto::of);
    }

    public AnimalDto trouver(Integer id) {
        return AnimalDto.of(charger(id));
    }

    public List<EspeceDto> especes() {
        return species.findAllOrderByCommonName().stream().map(EspeceDto::of).toList();
    }

    @Transactional
    public AnimalDto creer(AnimalForm form) {
        Animal animal = new Animal();
        appliquer(form, animal);
        return AnimalDto.of(animals.save(animal));
    }

    @Transactional
    public AnimalDto modifier(Integer id, AnimalForm form) {
        Animal animal = charger(id);
        appliquer(form, animal);
        return AnimalDto.of(animal); // pas de save : dirty checking
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public void supprimer(Integer id) {
        // deleteById ignore un id inconnu : on charge d'abord pour répondre 404
        Animal animal = charger(id);
        if (animals.aUnProprietaire(animal)) {
            throw new AnimalAdopteException(animal.getName());
        }
        animals.delete(animal);
    }

    private Animal charger(Integer id) {
        return animals.findById(id).orElseThrow(() -> new AnimalNotFoundException(id));
    }

    private void appliquer(AnimalForm form, Animal animal) {
        // getReferenceById ne lit rien : un id inconnu ne se révélerait qu'à l'écriture, en 500
        if (!species.existsById(form.especeId())) {
            throw new EspeceInconnueException(form.especeId());
        }
        animal.modifier(form.name(), form.sex(), form.color(),
                species.getReferenceById(form.especeId()));
    }
}
