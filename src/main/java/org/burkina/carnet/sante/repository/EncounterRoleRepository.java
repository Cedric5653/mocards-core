package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.EncounterRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EncounterRoleRepository extends JpaRepository<EncounterRole, Integer> {
    Optional<EncounterRole> findByUuid(String uuid);
    Optional<EncounterRole> findByName(String name);
    List<EncounterRole> findByRetiredFalse();
}


