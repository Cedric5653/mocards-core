package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.EncounterProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EncounterProviderRepository extends JpaRepository<EncounterProvider, Integer> {
    Optional<EncounterProvider> findByUuid(String uuid);
    List<EncounterProvider> findByEncounter_EncounterId(Integer encounterId);
    List<EncounterProvider> findByProvider_ProviderId(Integer providerId);
    List<EncounterProvider> findByEncounterRole_EncounterRoleId(Integer roleId);
}


