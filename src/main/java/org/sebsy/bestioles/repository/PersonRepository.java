package org.sebsy.bestioles.repository;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.NomComplet;
import org.sebsy.bestioles.model.Person;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer>, PersonRepositoryCustom {

    List<Person> findByLastnameOrFirstname(String lastname, String firstname);
    @RestResource(path = "majeurs", rel = "majeurs")
    List<Person> findByAgeGreaterThanEqual(@Param("age") int age);
    List<NomComplet> findByActiveTrue();
    Slice<Person> findByAgeLessThan(int age, Pageable pageable);
    List<Person> findByLastname(String lastName);

    @Query("SELECT p FROM Person p WHERE p.age BETWEEN :min AND :max ORDER BY p.age")
    List<Person> findByAgeBetweenOrderByAge(@Param("min") int min, @Param("max") int max);

    @Query("SELECT p FROM Person p JOIN p.animals a WHERE a = :animal")
    List<Person> findProprietairesDe(@Param("animal") Animal animal);
}
