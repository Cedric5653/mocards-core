package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.ConceptSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConceptSourceRepository extends JpaRepository<ConceptSource, Integer> {
    Optional<ConceptSource> findByUuid(String uuid);
    Optional<ConceptSource> findByName(String name);
    Optional<ConceptSource> findByUniqueId(String uniqueId);
    List<ConceptSource> findByRetiredFalse();
}

