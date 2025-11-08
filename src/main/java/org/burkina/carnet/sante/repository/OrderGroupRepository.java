package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.OrderGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderGroupRepository extends JpaRepository<OrderGroup, Integer> {
    Optional<OrderGroup> findByUuid(String uuid);
    List<OrderGroup> findByPatient_PatientId(Integer patientId);
    List<OrderGroup> findByEncounter_EncounterId(Integer encounterId);
}

