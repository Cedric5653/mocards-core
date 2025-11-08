package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.MedicationDispense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MedicationDispenseRepository extends JpaRepository<MedicationDispense, Integer> {
    Optional<MedicationDispense> findByUuid(String uuid);
    List<MedicationDispense> findByPatient_PatientId(Integer patientId);
    List<MedicationDispense> findByEncounter_EncounterId(Integer encounterId);
    List<MedicationDispense> findByDrug_DrugId(Integer drugId);
}

