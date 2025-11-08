package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Provider;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProviderRepository extends JpaRepository<Provider, Integer> {
    Optional<Provider> findByUuid(String uuid);
    Optional<Provider> findByIdentifier(String identifier);
    
    Page<Provider> findByRetiredFalse(Pageable pageable);
    Page<Provider> findByRole_ConceptIdAndRetiredFalse(Integer roleId, Pageable pageable);
    Page<Provider> findBySpeciality_ConceptIdAndRetiredFalse(Integer specialityId, Pageable pageable);
    
    List<Provider> findByPersonPersonId(Integer personId);
}

