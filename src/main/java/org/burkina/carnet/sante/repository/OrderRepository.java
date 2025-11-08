package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    Optional<Order> findByUuid(String uuid);
    Optional<Order> findByOrderNumber(String orderNumber);
    
    List<Order> findByPatientPatientId(Integer patientId);
    List<Order> findByEncounterEncounterId(Integer encounterId);
    List<Order> findByConceptConceptId(Integer conceptId);
    List<Order> findByOrdererUserId(Integer ordererId);
    List<Order> findByPreviousOrderOrderId(Integer previousOrderId);
    
    Page<Order> findByVoidedFalse(Pageable pageable);
    Page<Order> findByPatientPatientIdAndVoidedFalse(Integer patientId, Pageable pageable);
    Page<Order> findByVoidedFalseAndDateStoppedIsNull(Pageable pageable); // Ordres actifs
    
    List<Order> findByPatientPatientIdAndVoidedFalseAndDateStoppedIsNull(Integer patientId);
    List<Order> findByPatientPatientIdAndOrderTypeAndVoidedFalseAndDateStoppedIsNull(Integer patientId, String orderType);
}

