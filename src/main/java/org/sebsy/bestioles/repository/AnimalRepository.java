package org.sebsy.bestioles.repository;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Sex;
import org.sebsy.bestioles.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Integer> {

    List<Animal> findBySpecies(Species species);

    List<Animal> findBySpeciesCommonName(String commonName);

    List<Animal> findByColorIn(Collection<String> colors);

    long countBySex(Sex sex);

    @Query(value = "SELECT * FROM animal WHERE name LIKE CONCAT(:prefix, '%')", nativeQuery = true)
    List<Animal> findByNameStartingWithNative(@Param("prefix") String prefix);
}
