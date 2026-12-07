package org.sebsy.bestioles.repository;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.ParEspece;
import org.sebsy.bestioles.model.Sex;
import org.sebsy.bestioles.model.Species;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.sebsy.bestioles.rest.AnimalResume;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
@RepositoryRestResource(path = "animaux", collectionResourceRel = "animaux", itemResourceRel = "animal",
        excerptProjection = AnimalResume.class)
public interface AnimalRepository extends JpaRepository<Animal, Integer> {

    List<Animal> findBySpecies(Species species);

    @RestResource(exported = false)
    List<Animal> findBySpeciesCommonName(String commonName);

    List<Animal> findByColorIn(Collection<String> colors);

    long countBySex(Sex sex);

    @RestResource(exported = false)
    @EntityGraph(attributePaths = "species")
    List<Animal> findBySex(Sex sex);

    Page<Animal> findBySex(Sex sex, Pageable pageable);

    Slice<Animal> findBySpeciesCommonName(String commonName, Pageable pageable);

    Slice<Animal> findByNameContaining(String fragment, Pageable pageable);

    List<Animal> findBySexAndSpeciesCommonNameAndColorIsNotNull(Sex sex, String commonName);

    @Query("SELECT a FROM Animal a WHERE a.sex = :sex AND a.species.commonName = :commonName AND a.color IS NOT NULL")
    List<Animal> trouverMalesCouleurConnue(@Param("sex") Sex sex, @Param("commonName") String commonName);

    @Query(value = "SELECT * FROM animal WHERE name LIKE CONCAT(:prefix, '%')", nativeQuery = true)
    List<Animal> findByNameStartingWithNative(@Param("prefix") String prefix);

    @Query("SELECT a FROM Animal a WHERE NOT EXISTS (SELECT p FROM Person p JOIN p.animals pa WHERE pa = a)")
    List<Animal> findSansProprietaire();

    @Query("SELECT COUNT(p) > 0 FROM Person p JOIN p.animals a WHERE a = :animal")
    boolean aUnProprietaire(@Param("animal") Animal animal);

    @Query("""
            select new org.sebsy.bestioles.model.ParEspece(
            a.species.commonName, count(a))
            from Animal a group by a.species.commonName
            order by count(a) desc, a.species.commonName""")
    List<ParEspece> compterParEspece();

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Animal a SET a.color = :nouvelle WHERE a.color = :ancienne")
    int recolorer(@Param("ancienne") String ancienne, @Param("nouvelle") String nouvelle);
}
