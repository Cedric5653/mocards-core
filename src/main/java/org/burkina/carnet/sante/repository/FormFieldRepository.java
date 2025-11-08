package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.FormField;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité FormField
 */
@Repository
public interface FormFieldRepository extends JpaRepository<FormField, Integer> {
    
    Optional<FormField> findByUuid(String uuid);
    
    @Query("SELECT ff FROM FormField ff WHERE ff.form.formId = :formId ORDER BY ff.fieldNumber ASC")
    List<FormField> findByFormOrderByFieldNumber(@Param("formId") Integer formId);
    
    @Query("SELECT ff FROM FormField ff WHERE ff.field.fieldId = :fieldId")
    List<FormField> findByField(@Param("fieldId") Integer fieldId);
    
    @Query("SELECT ff FROM FormField ff WHERE ff.form.formId = :formId AND ff.required = true")
    List<FormField> findRequiredFieldsByForm(@Param("formId") Integer formId);
    
    @Query("SELECT ff FROM FormField ff WHERE ff.parent.formFieldId = :parentId")
    List<FormField> findByParent(@Param("parentId") Integer parentId);
}
