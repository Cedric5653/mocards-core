package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Diagnosis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiagnosisRepository extends JpaRepository<Diagnosis, Integer> {
    Optional<Diagnosis> findByUuid(String uuid);
    List<Diagnosis> findByPatient_PatientId(Integer patientId);
    List<Diagnosis> findByPatient_PatientIdAndVoidedFalse(Integer patientId);
    List<Diagnosis> findByEncounter_EncounterId(Integer encounterId);
    List<Diagnosis> findByConfirmedTrue();
    List<Diagnosis> findByPrimaryDiagnosisTrue();
}

