package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.ConceptClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConceptClassRepository extends JpaRepository<ConceptClass, Integer> {
    Optional<ConceptClass> findByUuid(String uuid);
    Optional<ConceptClass> findByName(String name);
}

