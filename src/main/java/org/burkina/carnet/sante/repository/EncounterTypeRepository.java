package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.EncounterType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EncounterTypeRepository extends JpaRepository<EncounterType, Integer> {
    Optional<EncounterType> findByUuid(String uuid);
    Optional<EncounterType> findByName(String name);
    List<EncounterType> findByRetiredFalse();
}

