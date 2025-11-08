package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.ConceptAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConceptAnswerRepository extends JpaRepository<ConceptAnswer, Integer> {
    List<ConceptAnswer> findByConceptConceptId(Integer conceptId);
}

