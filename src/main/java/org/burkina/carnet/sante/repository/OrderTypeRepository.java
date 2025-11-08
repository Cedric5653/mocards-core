package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.OrderType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderTypeRepository extends JpaRepository<OrderType, Integer> {
    Optional<OrderType> findByUuid(String uuid);
    Optional<OrderType> findByName(String name);
    List<OrderType> findByRetiredFalse();
}

