package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.ConceptMapType;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests pour ConceptMapTypeService
 */
@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
class ConceptMapTypeServiceTest {
    
    @Autowired
    private ConceptMapTypeService conceptMapTypeService;
    
    @Test
    void testCreateAndFindMapType() {
        // Créer un nouveau type de mapping
        ConceptMapType mapType = new ConceptMapType();
        mapType.setName("SAME-AS");
        mapType.setDescription("Indicates that the concepts are semantically identical");
        mapType.setIsHidden(false);
        mapType.setCreator(1);
        
        ConceptMapType saved = conceptMapTypeService.save(mapType);
        
        // Vérifications
        assertNotNull(saved);
        assertNotNull(saved.getConceptMapTypeId());
        assertEquals("SAME-AS", saved.getName());
        assertFalse(saved.getRetired());
        assertNotNull(saved.getUuid());
        
        // Recherche par nom
        Optional<ConceptMapType> found = conceptMapTypeService.findByName("SAME-AS");
        assertTrue(found.isPresent());
        assertEquals(saved.getConceptMapTypeId(), found.get().getConceptMapTypeId());
    }
    
    @Test
    void testFindAllVisible() {
        // Créer un type visible et un type caché
        ConceptMapType visible = new ConceptMapType("NARROWER-THAN", "Narrower than");
        visible.setIsHidden(false);
        visible.setCreator(1);
        conceptMapTypeService.save(visible);
        
        ConceptMapType hidden = new ConceptMapType("INTERNAL-MAP", "Internal mapping");
        hidden.setIsHidden(true);
        hidden.setCreator(1);
        conceptMapTypeService.save(hidden);
        
        // Trouver seulement les visibles
        List<ConceptMapType> visibleTypes = conceptMapTypeService.findAllVisible();
        
        assertTrue(visibleTypes.stream()
            .anyMatch(t -> "NARROWER-THAN".equals(t.getName())));
        assertFalse(visibleTypes.stream()
            .anyMatch(t -> "INTERNAL-MAP".equals(t.getName())));
    }
    
    @Test
    void testRetireMapType() {
        // Créer un type de mapping
        ConceptMapType mapType = new ConceptMapType("BROADER-THAN", "Broader than");
        mapType.setCreator(1);
        ConceptMapType saved = conceptMapTypeService.save(mapType);
        
        // Retirer le type
        ConceptMapType retired = conceptMapTypeService.retire(
            saved.getConceptMapTypeId(), 
            "No longer needed"
        );
        
        // Vérifications
        assertTrue(retired.getRetired());
        assertEquals("No longer needed", retired.getRetireReason());
        
        // Ne devrait plus apparaître dans les actifs
        List<ConceptMapType> active = conceptMapTypeService.findAllActive();
        assertFalse(active.stream()
            .anyMatch(t -> saved.getConceptMapTypeId().equals(t.getConceptMapTypeId())));
    }
}
