package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.RelationshipType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RelationshipTypeRepository extends JpaRepository<RelationshipType, Integer> {
    Optional<RelationshipType> findByUuid(String uuid);
    
    @Query("SELECT rt FROM RelationshipType rt WHERE rt.aIsToB = :aIsToB")
    Optional<RelationshipType> findByAIsToB(@Param("aIsToB") String aIsToB);
    
    List<RelationshipType> findByRetiredFalse();
}

