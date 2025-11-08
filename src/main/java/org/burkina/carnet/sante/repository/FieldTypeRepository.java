package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.FieldType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité FieldType
 */
@Repository
public interface FieldTypeRepository extends JpaRepository<FieldType, Integer> {
    
    Optional<FieldType> findByUuid(String uuid);
    
    Optional<FieldType> findByName(String name);
    boolean existsByName(String name);
    
    List<FieldType> findByIsSetTrue();
    
    List<FieldType> findByIsSetFalse();
}
