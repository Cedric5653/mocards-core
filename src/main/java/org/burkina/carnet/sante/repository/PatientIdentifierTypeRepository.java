package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.PatientIdentifierType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientIdentifierTypeRepository extends JpaRepository<PatientIdentifierType, Integer> {
    Optional<PatientIdentifierType> findByUuid(String uuid);
    Optional<PatientIdentifierType> findByName(String name);
    List<PatientIdentifierType> findByRetiredFalse();
    List<PatientIdentifierType> findByRequiredTrue();
}

