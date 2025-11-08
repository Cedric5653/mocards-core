package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Integer> {
    Optional<Visit> findByUuid(String uuid);
    List<Visit> findByPatient_PatientId(Integer patientId);
}

