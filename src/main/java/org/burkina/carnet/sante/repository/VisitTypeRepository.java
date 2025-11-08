package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.VisitType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VisitTypeRepository extends JpaRepository<VisitType, Integer> {
    Optional<VisitType> findByUuid(String uuid);
    Optional<VisitType> findByName(String name);
    List<VisitType> findByRetiredFalse();
}


