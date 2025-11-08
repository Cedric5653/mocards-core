package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Condition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConditionRepository extends JpaRepository<Condition, Integer> {
    Optional<Condition> findByUuid(String uuid);
    List<Condition> findByPatient_PatientId(Integer patientId);
    List<Condition> findByPatient_PatientIdAndVoidedFalse(Integer patientId);
    List<Condition> findByEncounter_EncounterId(Integer encounterId);
    List<Condition> findByClinicalStatus(String clinicalStatus);
    List<Condition> findByVoidedFalse();
}

