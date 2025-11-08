package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.PatientIdentifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientIdentifierRepository extends JpaRepository<PatientIdentifier, Integer> {
    Optional<PatientIdentifier> findByUuid(String uuid);
    List<PatientIdentifier> findByPatient_PatientId(Integer patientId);
    List<PatientIdentifier> findByPatient_PatientIdAndVoidedFalse(Integer patientId);
    Optional<PatientIdentifier> findByPatient_PatientIdAndPreferredTrue(Integer patientId);
    Optional<PatientIdentifier> findByIdentifier(String identifier);
    List<PatientIdentifier> findByIdentifierType_PatientIdentifierTypeId(Integer typeId);
}

