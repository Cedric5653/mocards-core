package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.FieldAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité FieldAnswer
 */
@Repository
public interface FieldAnswerRepository extends JpaRepository<FieldAnswer, Integer> {
    
    Optional<FieldAnswer> findByUuid(String uuid);
    
    @Query("SELECT fa FROM FieldAnswer fa WHERE fa.field.fieldId = :fieldId")
    List<FieldAnswer> findByField(@Param("fieldId") Integer fieldId);
    
    @Query("SELECT fa FROM FieldAnswer fa WHERE fa.answer.conceptId = :conceptId")
    List<FieldAnswer> findByAnswer(@Param("conceptId") Integer conceptId);
    
    @Query("SELECT fa FROM FieldAnswer fa WHERE fa.field.fieldId = :fieldId AND fa.answer.conceptId = :conceptId")
    Optional<FieldAnswer> findByFieldAndAnswer(@Param("fieldId") Integer fieldId, @Param("conceptId") Integer conceptId);
}
