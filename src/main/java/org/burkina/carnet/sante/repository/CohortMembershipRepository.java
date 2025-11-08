package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.CohortMembership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CohortMembershipRepository extends JpaRepository<CohortMembership, Integer> {
    Optional<CohortMembership> findByUuid(String uuid);
    List<CohortMembership> findByCohort_CohortId(Integer cohortId);
    List<CohortMembership> findByPatient_PatientId(Integer patientId);
    List<CohortMembership> findByVoidedFalse();
}

