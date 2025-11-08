package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Allergy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AllergyRepository extends JpaRepository<Allergy, Integer> {
    Optional<Allergy> findByUuid(String uuid);
    
    List<Allergy> findByPatientPatientId(Integer patientId);
    List<Allergy> findByPatientPatientIdAndVoidedFalse(Integer patientId);
    
    List<Allergy> findByAllergenConceptId(Integer allergenConceptId);
    List<Allergy> findBySeverityConceptId(Integer severityConceptId);
    List<Allergy> findByAllergenTypeConceptId(Integer allergenTypeConceptId);
    
    Page<Allergy> findByVoidedFalse(Pageable pageable);
    Page<Allergy> findByPatientPatientIdAndVoidedFalse(Integer patientId, Pageable pageable);
}

