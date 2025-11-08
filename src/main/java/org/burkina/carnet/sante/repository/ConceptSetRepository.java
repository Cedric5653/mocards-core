package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.ConceptSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConceptSetRepository extends JpaRepository<ConceptSet, Integer> {
    List<ConceptSet> findByConceptSetConceptId(Integer conceptSetId);
}

