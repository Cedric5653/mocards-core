package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Relationship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RelationshipRepository extends JpaRepository<Relationship, Integer> {
    Optional<Relationship> findByUuid(String uuid);
    List<Relationship> findByPersonA_PersonId(Integer personId);
    List<Relationship> findByPersonB_PersonId(Integer personId);
    List<Relationship> findByPersonA_PersonIdAndVoidedFalse(Integer personId);
    List<Relationship> findByPersonB_PersonIdAndVoidedFalse(Integer personId);
    List<Relationship> findByRelationshipType_RelationshipTypeId(Integer typeId);
}

