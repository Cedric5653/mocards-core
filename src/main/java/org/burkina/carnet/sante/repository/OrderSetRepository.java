package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.OrderSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderSetRepository extends JpaRepository<OrderSet, Integer> {
    Optional<OrderSet> findByUuid(String uuid);
    Optional<OrderSet> findByName(String name);
    List<OrderSet> findByRetiredFalse();
}

