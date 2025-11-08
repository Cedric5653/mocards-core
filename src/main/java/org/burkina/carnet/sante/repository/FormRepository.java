package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Form;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité Form
 */
@Repository
public interface FormRepository extends JpaRepository<Form, Integer> {
    
    Optional<Form> findByUuid(String uuid);
    
    List<Form> findByRetiredFalse();
    
    List<Form> findByPublishedTrueAndRetiredFalse();
    
    Optional<Form> findByNameAndVersion(String name, String version);
    
    List<Form> findByName(String name);
    
    @Query("SELECT f FROM Form f WHERE f.encounterType.encounterTypeId = :encounterTypeId AND f.retired = false")
    List<Form> findByEncounterType(@Param("encounterTypeId") Integer encounterTypeId);
    
    @Query("SELECT f FROM Form f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :name, '%')) AND f.retired = false")
    List<Form> searchByName(@Param("name") String name);
    
    @Query("SELECT f FROM Form f LEFT JOIN FETCH f.formFields ff WHERE f.formId = :formId")
    Optional<Form> findByIdWithFields(@Param("formId") Integer formId);
}
