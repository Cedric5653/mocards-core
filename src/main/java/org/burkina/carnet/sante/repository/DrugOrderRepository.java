package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.DrugOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DrugOrderRepository extends JpaRepository<DrugOrder, Integer> {
    Optional<DrugOrder> findByOrderId(Integer orderId);
    List<DrugOrder> findAll();
}


