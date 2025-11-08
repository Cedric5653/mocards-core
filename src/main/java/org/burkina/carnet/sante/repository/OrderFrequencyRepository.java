package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.OrderFrequency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderFrequencyRepository extends JpaRepository<OrderFrequency, Integer> {
    Optional<OrderFrequency> findByUuid(String uuid);
    Optional<OrderFrequency> findByName(String name);
    List<OrderFrequency> findByRetiredFalse();
}

