package org.sebsy.bestioles.repository;

import org.sebsy.bestioles.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    @Transactional
    long deleteByLabel(String label);
}
