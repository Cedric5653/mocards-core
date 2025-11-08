package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.ConceptDatatype;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConceptDatatypeRepository extends JpaRepository<ConceptDatatype, Integer> {
    Optional<ConceptDatatype> findByUuid(String uuid);
    Optional<ConceptDatatype> findByName(String name);
    boolean existsByName(String name);
}

