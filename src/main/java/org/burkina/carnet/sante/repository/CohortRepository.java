package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Cohort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CohortRepository extends JpaRepository<Cohort, Integer> {
    Optional<Cohort> findByUuid(String uuid);
    Optional<Cohort> findByName(String name);
    List<Cohort> findByVoidedFalse();
}

