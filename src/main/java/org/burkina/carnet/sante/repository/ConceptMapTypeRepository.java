package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.ConceptMapType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour ConceptMapType
 */
@Repository
public interface ConceptMapTypeRepository extends JpaRepository<ConceptMapType, Integer> {
    
    /**
     * Recherche un type de mapping par son nom
     */
    Optional<ConceptMapType> findByName(String name);

    boolean existsByName(String name);
    
    /**
     * Liste tous les types de mapping non retirés
     */
    List<ConceptMapType> findByRetiredFalse();
    
    /**
     * Liste tous les types de mapping visibles (non hidden)
     */
    List<ConceptMapType> findByIsHiddenFalseAndRetiredFalse();
    
    /**
     * Recherche par UUID
     */
    Optional<ConceptMapType> findByUuid(String uuid);
}
