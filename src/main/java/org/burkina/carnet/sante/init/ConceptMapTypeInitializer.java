package org.burkina.carnet.sante.init;

import org.burkina.carnet.sante.entity.ConceptMapType;
import org.burkina.carnet.sante.service.ConceptMapTypeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Initialise les types de mapping de concepts standards pour MOCARD
 * Désactivé en mode test pour éviter les conflits avec les tests unitaires
 */
@Component
@Profile("!test") // Ne s'exécute PAS en mode test
@Order(3) // Après DataInitializer (roles/privileges)
public class ConceptMapTypeInitializer implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(ConceptMapTypeInitializer.class);
    
    @Autowired
    private ConceptMapTypeService conceptMapTypeService;
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("🔄 Initialisation des types de mapping de concepts...");
        
        try {
            // Types de mapping standards pour le système MOCARD
            createMapTypeIfNotExists(
                "SAME-AS", 
                "The terms mean the same thing, i.e., they can be used interchangeably",
                false
            );
            
            createMapTypeIfNotExists(
                "NARROWER-THAN", 
                "The reference term has a narrower meaning than the mapped concept",
                false
            );
            
            createMapTypeIfNotExists(
                "BROADER-THAN", 
                "The reference term has a broader meaning than the mapped concept",
                false
            );
            
            createMapTypeIfNotExists(
                "ASSOCIATED-WITH", 
                "The terms are associated with each other but neither is narrower or broader",
                false
            );
            
            createMapTypeIfNotExists(
                "REPLACED-BY", 
                "The mapped concept has been replaced by the referenced term",
                false
            );
            
            createMapTypeIfNotExists(
                "MAPS-TO", 
                "Generic mapping type when the relationship is not more specifically defined",
                false
            );
            
            // Types internes (hidden)
            createMapTypeIfNotExists(
                "INTERNAL-MAP", 
                "Internal system mapping not visible to users",
                true
            );
            
            logger.info("✅ Types de mapping initialisés avec succès");
            
        } catch (Exception e) {
            logger.error("❌ Erreur lors de l'initialisation des types de mapping", e);
        }
    }
    
    private void createMapTypeIfNotExists(String name, String description, boolean isHidden) {
        if (conceptMapTypeService.findByName(name).isEmpty()) {
            ConceptMapType mapType = new ConceptMapType(name, description);
            mapType.setIsHidden(isHidden);
            mapType.setCreator(1);
            conceptMapTypeService.save(mapType);
            logger.info("  ✓ Créé type de mapping: {}", name);
        } else {
            logger.debug("  ℹ Type de mapping existe déjà: {}", name);
        }
    }
}
