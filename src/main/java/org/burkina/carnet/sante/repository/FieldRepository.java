package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Field;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité Field
 */
@Repository
public interface FieldRepository extends JpaRepository<Field, Integer> {
    
    Optional<Field> findByUuid(String uuid);
    
    List<Field> findByRetiredFalse();
    
    List<Field> findByName(String name);
    
    @Query("SELECT f FROM Field f WHERE f.fieldType.fieldTypeId = :fieldTypeId AND f.retired = false")
    List<Field> findByFieldType(@Param("fieldTypeId") Integer fieldTypeId);
    
    @Query("SELECT f FROM Field f WHERE f.concept.conceptId = :conceptId AND f.retired = false")
    List<Field> findByConcept(@Param("conceptId") Integer conceptId);
    
    @Query("SELECT f FROM Field f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :name, '%')) AND f.retired = false")
    List<Field> searchByName(@Param("name") String name);
    
    @Query("SELECT f FROM Field f LEFT JOIN FETCH f.answers WHERE f.fieldId = :fieldId")
    Optional<Field> findByIdWithAnswers(@Param("fieldId") Integer fieldId);
}
