package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Encounter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EncounterRepository extends JpaRepository<Encounter, Integer> {
    Optional<Encounter> findByUuid(String uuid);
    List<Encounter> findByPatient_PatientId(Integer patientId);
}

