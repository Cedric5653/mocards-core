package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Concept;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConceptRepository extends JpaRepository<Concept, Integer> {
    
    Optional<Concept> findByUuid(String uuid);
    
    Page<Concept> findByRetiredFalse(Pageable pageable);
    
    /**
     * Recherche de concepts par nom (recherche partielle dans les noms)
     */
    @Query("SELECT DISTINCT c FROM Concept c " +
           "JOIN c.names n " +
           "WHERE LOWER(n.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) " +
           "AND c.retired = false")
    List<Concept> searchByName(@Param("searchTerm") String searchTerm);
    
    /**
     * Recherche de concepts par nom et datatype
     */
    @Query("SELECT DISTINCT c FROM Concept c " +
           "JOIN c.names n " +
           "WHERE LOWER(n.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) " +
           "AND c.datatype.conceptDatatypeId = :datatypeId " +
           "AND c.retired = false")
    List<Concept> searchByNameAndDatatype(@Param("searchTerm") String searchTerm, 
                                          @Param("datatypeId") Integer datatypeId);
    
    /**
     * Trouve les concepts par classe
     */
    List<Concept> findByConceptClassConceptClassId(Integer conceptClassId);
    
    /**
     * Trouve les concepts par datatype
     */
    List<Concept> findByDatatypeConceptDatatypeId(Integer conceptDatatypeId);
    
    /**
     * Trouve tous les concept sets
     */
    List<Concept> findByIsSetTrue();
}

