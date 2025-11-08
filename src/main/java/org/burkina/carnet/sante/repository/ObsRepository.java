package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Obs;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ObsRepository extends JpaRepository<Obs, Integer> {
    Optional<Obs> findByUuid(String uuid);
    
    List<Obs> findByPersonPersonId(Integer personId);
    List<Obs> findByConceptConceptId(Integer conceptId);
    List<Obs> findByEncounterEncounterId(Integer encounterId);
    
    Page<Obs> findByVoidedFalse(Pageable pageable);
    Page<Obs> findByPersonPersonIdAndVoidedFalse(Integer personId, Pageable pageable);
    Page<Obs> findByConceptConceptIdAndVoidedFalse(Integer conceptId, Pageable pageable);
    
    List<Obs> findByObsGroupObsId(Integer obsGroupId);
}

