package org.burkina.carnet.sante.config;

import org.burkina.carnet.sante.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test d'intégration pour DataSeeder
 * Valide que toutes les données de référence sont correctement peuplées
 */
@SpringBootTest
@ActiveProfiles("test")
class DataSeederIntegrationTest {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PrivilegeRepository privilegeRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private FieldTypeRepository fieldTypeRepository;
    
    @Autowired
    private ConceptClassRepository conceptClassRepository;
    
    @Autowired
    private ConceptDatatypeRepository conceptDatatypeRepository;
    
    @Autowired
    private EncounterTypeRepository encounterTypeRepository;
    
    @Autowired
    private EncounterRoleRepository encounterRoleRepository;
    
    @Autowired
    private OrderTypeRepository orderTypeRepository;
    
    @Autowired
    private VisitTypeRepository visitTypeRepository;
    
    @Autowired
    private PatientIdentifierTypeRepository patientIdentifierTypeRepository;
    
    @Autowired
    private RelationshipTypeRepository relationshipTypeRepository;
    
    @Autowired
    private PersonAttributeTypeRepository personAttributeTypeRepository;
    
    @Autowired
    private ConceptMapTypeRepository conceptMapTypeRepository;

    @Test
    void testSystemUserCreated() {
        var adminUser = userRepository.findByUsername("admin");
        assertTrue(adminUser.isPresent(), "L'utilisateur admin doit exister");
        assertEquals("admin", adminUser.get().getUsername());
        assertNotNull(adminUser.get().getUserId(), "L'ID utilisateur ne doit pas être null");
    }

    @Test
    void testPrivilegesSeeded() {
        long count = privilegeRepository.count();
        assertTrue(count >= 20, "Au moins 20 privilèges doivent être créés, trouvé: " + count);
        
        assertNotNull(privilegeRepository.findByPrivilege("View Patients"));
        assertNotNull(privilegeRepository.findByPrivilege("Add Patients"));
        assertNotNull(privilegeRepository.findByPrivilege("System Administration"));
    }

    @Test
    void testRolesSeeded() {
        long count = roleRepository.count();
        assertTrue(count >= 5, "Au moins 5 rôles doivent être créés, trouvé: " + count);
        
        assertNotNull(roleRepository.findByRole("System Administrator"));
        assertNotNull(roleRepository.findByRole("Provider"));
    }

    @Test
    void testFieldTypesSeeded() {
        long count = fieldTypeRepository.count();
        assertTrue(count >= 8, "Au moins 8 types de champs doivent être créés, trouvé: " + count);
        
        assertTrue(fieldTypeRepository.findByName("Text").isPresent());
        assertTrue(fieldTypeRepository.findByName("Numeric").isPresent());
        assertTrue(fieldTypeRepository.findByName("Coded").isPresent());
    }

    @Test
    void testConceptClassesSeeded() {
        long count = conceptClassRepository.count();
        assertTrue(count >= 10, "Au moins 10 classes de concepts doivent être créées, trouvé: " + count);
        
        assertTrue(conceptClassRepository.findByName("Drug").isPresent());
        assertTrue(conceptClassRepository.findByName("Test").isPresent());
        assertTrue(conceptClassRepository.findByName("Diagnosis").isPresent());
    }

    @Test
    void testConceptDatatypesSeeded() {
        long count = conceptDatatypeRepository.count();
        assertTrue(count >= 10, "Au moins 10 types de données de concepts doivent être créés, trouvé: " + count);
        
        assertTrue(conceptDatatypeRepository.findByName("Numeric").isPresent());
        assertTrue(conceptDatatypeRepository.findByName("Coded").isPresent());
        assertTrue(conceptDatatypeRepository.findByName("Text").isPresent());
    }

    @Test
    void testEncounterTypesSeeded() {
        long count = encounterTypeRepository.count();
        assertTrue(count >= 10, "Au moins 10 types d'encounters doivent être créés, trouvé: " + count);
        
        assertTrue(encounterTypeRepository.findByName("Consultation initiale").isPresent());
        assertTrue(encounterTypeRepository.findByName("Vaccination").isPresent());
    }

    @Test
    void testEncounterRolesSeeded() {
        long count = encounterRoleRepository.count();
        assertTrue(count >= 5, "Au moins 5 rôles d'encounters doivent être créés, trouvé: " + count);
        
        assertTrue(encounterRoleRepository.findByName("Attending Provider").isPresent());
        assertTrue(encounterRoleRepository.findByName("Nurse").isPresent());
    }

    @Test
    void testOrderTypesSeeded() {
        long count = orderTypeRepository.count();
        assertTrue(count >= 3, "Au moins 3 types de commandes doivent être créés, trouvé: " + count);
        
        assertTrue(orderTypeRepository.findByName("Drug Order").isPresent());
        assertTrue(orderTypeRepository.findByName("Test Order").isPresent());
    }

    @Test
    void testVisitTypesSeeded() {
        long count = visitTypeRepository.count();
        assertTrue(count >= 4, "Au moins 4 types de visites doivent être créés, trouvé: " + count);
        
        assertTrue(visitTypeRepository.findByName("Outpatient").isPresent());
        assertTrue(visitTypeRepository.findByName("Emergency").isPresent());
    }

    @Test
    void testPatientIdentifierTypesSeeded() {
        long count = patientIdentifierTypeRepository.count();
        assertTrue(count >= 4, "Au moins 4 types d'identifiants patients doivent être créés, trouvé: " + count);
        
        assertTrue(patientIdentifierTypeRepository.findByName("Numéro National").isPresent());
        assertTrue(patientIdentifierTypeRepository.findByName("Numéro Hospitalier").isPresent());
    }

    @Test
    void testRelationshipTypesSeeded() {
        long count = relationshipTypeRepository.count();
        assertTrue(count >= 5, "Au moins 5 types de relations doivent être créés, trouvé: " + count);
        
        assertTrue(relationshipTypeRepository.findByAIsToB("Parent").isPresent());
        assertTrue(relationshipTypeRepository.findByAIsToB("Conjoint(e)").isPresent());
    }

    @Test
    void testPersonAttributeTypesSeeded() {
        long count = personAttributeTypeRepository.count();
        assertTrue(count >= 6, "Au moins 6 types d'attributs de personnes doivent être créés, trouvé: " + count);
        
        assertTrue(personAttributeTypeRepository.findByName("Téléphone").isPresent());
        assertTrue(personAttributeTypeRepository.findByName("Email").isPresent());
    }

    @Test
    void testConceptMapTypesSeeded() {
        long count = conceptMapTypeRepository.count();
        assertTrue(count >= 5, "Au moins 5 types de mapping de concepts doivent être créés, trouvé: " + count);
        
        assertTrue(conceptMapTypeRepository.findByName("SAME-AS").isPresent());
        assertTrue(conceptMapTypeRepository.findByName("BROADER-THAN").isPresent());
    }

    @Test
    void testTotalRecordsSeeded() {
        long totalRecords = 
            privilegeRepository.count() +
            roleRepository.count() +
            fieldTypeRepository.count() +
            conceptClassRepository.count() +
            conceptDatatypeRepository.count() +
            encounterTypeRepository.count() +
            encounterRoleRepository.count() +
            orderTypeRepository.count() +
            visitTypeRepository.count() +
            patientIdentifierTypeRepository.count() +
            relationshipTypeRepository.count() +
            personAttributeTypeRepository.count() +
            conceptMapTypeRepository.count();
        
        assertTrue(totalRecords >= 85, 
            "Au moins 85 enregistrements au total doivent être créés, trouvé: " + totalRecords);
        
        System.out.println("✅ Total d'enregistrements créés: " + totalRecords);
    }
}
