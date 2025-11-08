package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Drug;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DrugRepository extends JpaRepository<Drug, Integer> {
    Optional<Drug> findByUuid(String uuid);
    Optional<Drug> findByName(String name);
    Optional<Drug> findByNameContainingIgnoreCase(String name);
    
    Page<Drug> findByRetiredFalse(Pageable pageable);
    Page<Drug> findByCombinationAndRetiredFalse(Boolean combination, Pageable pageable);
    Page<Drug> findByConceptConceptIdAndRetiredFalse(Integer conceptId, Pageable pageable);
    Page<Drug> findByDosageFormConceptIdAndRetiredFalse(Integer dosageFormId, Pageable pageable);
    
    List<Drug> findByNameContainingIgnoreCaseAndRetiredFalse(String name);
}

