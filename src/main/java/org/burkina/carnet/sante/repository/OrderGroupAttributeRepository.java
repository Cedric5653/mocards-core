package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.OrderGroupAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderGroupAttributeRepository extends JpaRepository<OrderGroupAttribute, Integer> {
    Optional<OrderGroupAttribute> findByUuid(String uuid);
    List<OrderGroupAttribute> findByOrderGroup_OrderGroupId(Integer orderGroupId);
}

