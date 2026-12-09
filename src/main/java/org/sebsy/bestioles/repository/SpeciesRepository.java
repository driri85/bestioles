package org.sebsy.bestioles.repository;

import java.util.List;
import java.util.Optional;
import org.sebsy.bestioles.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SpeciesRepository extends JpaRepository<Species, Integer> {

    Optional<Species> findFirstByCommonName(String commonName);

    List<Species> findByLatinNameContainingIgnoreCase(String latinName);

    @Query("SELECT s FROM Species s ORDER BY s.commonName")
    List<Species> findAllOrderByCommonName();

    @Query("SELECT s FROM Species s WHERE s.commonName LIKE :pattern")
    List<Species> findByCommonNameLike(@Param("pattern") String pattern);
}
