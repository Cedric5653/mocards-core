package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {
    Optional<Patient> findByPatientIdentifier(String patientIdentifier);
    Optional<Patient> findByUuid(String uuid);
    Boolean existsByPatientIdentifier(String patientIdentifier);
}

