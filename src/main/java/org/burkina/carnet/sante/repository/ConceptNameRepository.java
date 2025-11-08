package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.ConceptName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConceptNameRepository extends JpaRepository<ConceptName, Integer> {
    Optional<ConceptName> findByUuid(String uuid);
    List<ConceptName> findByConceptConceptId(Integer conceptId);
    List<ConceptName> findByConceptConceptIdAndLocale(Integer conceptId, String locale);
    Optional<ConceptName> findByConceptConceptIdAndLocaleAndLocalePreferredTrue(Integer conceptId, String locale);
}

