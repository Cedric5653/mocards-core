package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.junit.jupiter.api.BeforeEach;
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
 * Tests d'intégration pour le système de mapping de concepts
 */
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD) 
@Transactional
class ConceptMappingIntegrationTest {
    
    @Autowired
    private ConceptService conceptService;
    
    @Autowired
    private ConceptMapTypeService conceptMapTypeService;
    
    @Autowired
    private ConceptReferenceMapService conceptReferenceMapService;
    
    @Autowired
    private ConceptSourceRepository conceptSourceRepository;
    
    @Autowired
    private ConceptDatatypeRepository conceptDatatypeRepository;
    
    @Autowired
    private ConceptClassRepository conceptClassRepository;
    
    private ConceptDatatype textDatatype;
    private ConceptClass diagnosisClass;
    
    @BeforeEach
    void setUp() {
        // Créer un datatype si nécessaire
        textDatatype = new ConceptDatatype();
        textDatatype.setName("Text");
        textDatatype.setDescription("Text datatype");
        textDatatype.setHl7Abbreviation("ST");
        textDatatype.setCreator(1);
        textDatatype = conceptDatatypeRepository.save(textDatatype);
        
        // Créer une classe si nécessaire
        diagnosisClass = new ConceptClass();
        diagnosisClass.setName("Diagnosis");
        diagnosisClass.setDescription("Diagnosis class");
        diagnosisClass.setCreator(1);
        diagnosisClass = conceptClassRepository.save(diagnosisClass);
    }
    
    @Test
    void testCreateConceptWithMapping() {
        // 1. Créer une source (ex: ICD-10)
        ConceptSource icd10 = new ConceptSource();
        icd10.setName("ICD-10");
        icd10.setDescription("International Classification of Diseases");
        icd10.setHl7Code("ICD10");
        icd10.setCreator(1);
        icd10 = conceptSourceRepository.save(icd10);
        
        // 2. Créer un type de mapping
        ConceptMapType sameAs = new ConceptMapType("SAME-AS", "Same as");
        sameAs.setCreator(1);
        sameAs = conceptMapTypeService.save(sameAs);
        
        // 3. Créer un concept
        Concept malaria = conceptService.createConcept(
            textDatatype.getConceptDatatypeId(), 
            diagnosisClass.getConceptClassId(), 
            "Paludisme", 
            "fr_FR", 
            1
        );
        
        // 4. Ajouter un mapping ICD-10
        ConceptReferenceMap mapping = new ConceptReferenceMap(
            malaria, 
            icd10, 
            sameAs, 
            "B50.9"
        );
        mapping.setConceptReferenceTermName("Paludisme, sans précision");
        mapping.setCreator(1);
        
        ConceptReferenceMap savedMapping = conceptReferenceMapService.save(mapping);
        
        // Vérifications
        assertNotNull(savedMapping);
        assertNotNull(savedMapping.getConceptMapId());
        assertEquals("B50.9", savedMapping.getConceptReferenceTermCode());
        assertEquals(malaria.getConceptId(), savedMapping.getConcept().getConceptId());
        
        // 5. Récupérer les mappings du concept
        List<ConceptReferenceMap> mappings = conceptService.getConceptMappings(malaria.getConceptId());
        assertEquals(1, mappings.size());
        assertEquals("B50.9", mappings.get(0).getConceptReferenceTermCode());
    }
    
    @Test
    void testSearchConceptByExternalCode() {
        // Créer source et type
        ConceptSource snomed = new ConceptSource();
        snomed.setName("SNOMED CT");
        snomed.setDescription("SNOMED Clinical Terms");
        snomed.setHl7Code("SCT");
        snomed.setCreator(1);
        snomed = conceptSourceRepository.save(snomed);
        
        ConceptMapType sameAs = new ConceptMapType("SAME-AS-MAP", "Same as");
        sameAs.setCreator(1);
        sameAs = conceptMapTypeService.save(sameAs);
        
        // Créer un concept
        Concept diabetes = conceptService.createConcept(
            textDatatype.getConceptDatatypeId(), 
            diagnosisClass.getConceptClassId(), 
            "Diabète", 
            "fr_FR", 
            1
        );
        
        // Ajouter mapping SNOMED
        ConceptReferenceMap mapping = new ConceptReferenceMap(
            diabetes,
            snomed,
            sameAs,
            "73211009"
        );
        mapping.setConceptReferenceTermName("Diabetes mellitus");
        mapping.setCreator(1);
        conceptReferenceMapService.save(mapping);
        
        // Recherche inverse : trouver concept par code SNOMED
        List<Concept> found = conceptService.findByExternalMapping("SNOMED CT", "73211009");
        
        assertNotNull(found);
        assertEquals(1, found.size());
        assertEquals(diabetes.getConceptId(), found.get(0).getConceptId());
    }
    
    @Test
    void testSearchConceptByName() {
        // Créer plusieurs concepts avec des noms similaires
        Concept hypertension = conceptService.createConcept(
            textDatatype.getConceptDatatypeId(), 
            diagnosisClass.getConceptClassId(), 
            "Hypertension artérielle", 
            "fr_FR", 
            1
        );
        Concept hypotension = conceptService.createConcept(
            textDatatype.getConceptDatatypeId(), 
            diagnosisClass.getConceptClassId(), 
            "Hypotension", 
            "fr_FR", 
            1
        );
        
        // Recherche par nom partiel
        List<Concept> results = conceptService.searchByName("hyper");
        
        assertTrue(results.size() >= 1);
        assertTrue(results.stream()
            .anyMatch(c -> c.getConceptId().equals(hypertension.getConceptId())));
    }
    
    @Test
    void testMultipleMappingsForOneConcept() {
        // Créer sources
        ConceptSource icd10 = new ConceptSource();
        icd10.setName("ICD-10-TEST");
        icd10.setDescription("ICD-10");
        icd10.setCreator(1);
        icd10 = conceptSourceRepository.save(icd10);
        
        ConceptSource ciel = new ConceptSource();
        ciel.setName("CIEL-TEST");
        ciel.setDescription("Columbia International eHealth Laboratory");
        ciel.setCreator(1);
        ciel = conceptSourceRepository.save(ciel);
        
        // Créer type
        ConceptMapType sameAs = new ConceptMapType("SAME-AS-MULTI", "Same as");
        sameAs.setCreator(1);
        sameAs = conceptMapTypeService.save(sameAs);
        
        // Créer concept
        Concept asthma = conceptService.createConcept(
            textDatatype.getConceptDatatypeId(), 
            diagnosisClass.getConceptClassId(), 
            "Asthme", 
            "fr_FR", 
            1
        );
        
        // Ajouter multiple mappings
        ConceptReferenceMap icd10Map = new ConceptReferenceMap(asthma, icd10, sameAs, "J45.9");
        icd10Map.setCreator(1);
        conceptReferenceMapService.save(icd10Map);
        
        ConceptReferenceMap cielMap = new ConceptReferenceMap(asthma, ciel, sameAs, "121375");
        cielMap.setCreator(1);
        conceptReferenceMapService.save(cielMap);
        
        // Récupérer tous les mappings
        List<ConceptReferenceMap> mappings = conceptService.getConceptMappings(asthma.getConceptId());
        
        assertEquals(2, mappings.size());
        assertTrue(mappings.stream().anyMatch(m -> "J45.9".equals(m.getConceptReferenceTermCode())));
        assertTrue(mappings.stream().anyMatch(m -> "121375".equals(m.getConceptReferenceTermCode())));
    }
}
