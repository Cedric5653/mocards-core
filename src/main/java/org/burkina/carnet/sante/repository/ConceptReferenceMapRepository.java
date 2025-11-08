package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.ConceptReferenceMap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour ConceptReferenceMap
 */
@Repository
public interface ConceptReferenceMapRepository extends JpaRepository<ConceptReferenceMap, Integer> {
    
    /**
     * Trouve tous les mappings pour un concept donné
     */
    List<ConceptReferenceMap> findByConceptConceptId(Integer conceptId);
    
    /**
     * Trouve tous les mappings pour une source donnée
     */
    List<ConceptReferenceMap> findByConceptSourceConceptSourceId(Integer conceptSourceId);
    
    /**
     * Trouve un mapping spécifique par concept, source et code
     */
    @Query("SELECT m FROM ConceptReferenceMap m " +
           "WHERE m.concept.conceptId = :conceptId " +
           "AND m.conceptSource.conceptSourceId = :sourceId " +
           "AND m.conceptReferenceTermCode = :code")
    Optional<ConceptReferenceMap> findByConceptAndSourceAndCode(
        @Param("conceptId") Integer conceptId,
        @Param("sourceId") Integer sourceId,
        @Param("code") String code
    );
    
    /**
     * Trouve tous les mappings d'un type donné pour un concept
     */
    @Query("SELECT m FROM ConceptReferenceMap m " +
           "WHERE m.concept.conceptId = :conceptId " +
           "AND m.conceptMapType.conceptMapTypeId = :mapTypeId")
    List<ConceptReferenceMap> findByConceptAndMapType(
        @Param("conceptId") Integer conceptId,
        @Param("mapTypeId") Integer mapTypeId
    );
    
    /**
     * Recherche par code dans une source externe
     */
    @Query("SELECT m FROM ConceptReferenceMap m " +
           "WHERE m.conceptSource.name = :sourceName " +
           "AND m.conceptReferenceTermCode = :code")
    List<ConceptReferenceMap> findBySourceNameAndCode(
        @Param("sourceName") String sourceName,
        @Param("code") String code
    );
    
    /**
     * Recherche par UUID
     */
    Optional<ConceptReferenceMap> findByUuid(String uuid);
}
