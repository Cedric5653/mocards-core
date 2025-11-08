package org.burkina.carnet.sante.init;

import org.burkina.carnet.sante.entity.FieldType;
import org.burkina.carnet.sante.repository.FieldTypeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Initialise les types de champs standards
 */
@Component
@Profile("!test")
@Order(4) // Après ConceptMapTypeInitializer
public class FieldTypeInitializer implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(FieldTypeInitializer.class);
    
    @Autowired
    private FieldTypeRepository fieldTypeRepository;
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("🔄 Initialisation des types de champs...");
        
        try {
            // Types de base
            createFieldTypeIfNotExists("TEXT", "Simple text input field", false);
            createFieldTypeIfNotExists("NUMERIC", "Numeric input field", false);
            createFieldTypeIfNotExists("CODED", "Coded field with concept answers", false);
            createFieldTypeIfNotExists("DATE", "Date input field", false);
            createFieldTypeIfNotExists("DATETIME", "Date and time input field", false);
            createFieldTypeIfNotExists("BOOLEAN", "Yes/No checkbox field", false);
            createFieldTypeIfNotExists("TEXTAREA", "Multi-line text input", false);
            
            // Types complexes
            createFieldTypeIfNotExists("CONCEPT", "Concept selector field", false);
            createFieldTypeIfNotExists("DATABASE", "Database-linked field", false);
            createFieldTypeIfNotExists("SET", "Set/Group of fields", true);
            
            logger.info("✅ Types de champs initialisés avec succès");
            
        } catch (Exception e) {
            logger.error("❌ Erreur lors de l'initialisation des types de champs", e);
        }
    }
    
    private void createFieldTypeIfNotExists(String name, String description, Boolean isSet) {
        if (fieldTypeRepository.findByName(name).isEmpty()) {
            FieldType fieldType = new FieldType(name, description, isSet);
            fieldType.setCreator(1);
            fieldTypeRepository.save(fieldType);
            logger.info("  ✓ Créé type de champ: {}", name);
        } else {
            logger.debug("  ℹ Type de champ existe déjà: {}", name);
        }
    }
}
