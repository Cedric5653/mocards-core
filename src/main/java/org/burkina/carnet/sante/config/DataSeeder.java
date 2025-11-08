package org.burkina.carnet.sante.config;

import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * DataSeeder - Peuple la base de données avec les données de référence
 * 
 * S'exécute automatiquement au démarrage de l'application après les migrations Liquibase.
 * Idempotent : vérifie l'existence des données avant insertion.
 * 
 * Ordre d'exécution :
 * 1. Liquibase migrations (crée les tables)
 * 2. DataSeeder (peuple les données de référence)
 * 3. Application prête
 */
@Component
@Order(1)
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    // Repositories
    private final UserRepository userRepository;
    private final PersonRepository personRepository;
    private final PrivilegeRepository privilegeRepository;
    private final RoleRepository roleRepository;
    private final FieldTypeRepository fieldTypeRepository;
    private final ConceptClassRepository conceptClassRepository;
    private final ConceptDatatypeRepository conceptDatatypeRepository;
    private final EncounterTypeRepository encounterTypeRepository;
    private final EncounterRoleRepository encounterRoleRepository;
    private final OrderTypeRepository orderTypeRepository;
    private final VisitTypeRepository visitTypeRepository;
    private final PatientIdentifierTypeRepository patientIdentifierTypeRepository;
    private final RelationshipTypeRepository relationshipTypeRepository;
    private final PersonAttributeTypeRepository personAttributeTypeRepository;
    private final ConceptMapTypeRepository conceptMapTypeRepository;

    // Constructor injection
    public DataSeeder(
            UserRepository userRepository,
            PersonRepository personRepository,
            PrivilegeRepository privilegeRepository,
            RoleRepository roleRepository,
            FieldTypeRepository fieldTypeRepository,
            ConceptClassRepository conceptClassRepository,
            ConceptDatatypeRepository conceptDatatypeRepository,
            EncounterTypeRepository encounterTypeRepository,
            EncounterRoleRepository encounterRoleRepository,
            OrderTypeRepository orderTypeRepository,
            VisitTypeRepository visitTypeRepository,
            PatientIdentifierTypeRepository patientIdentifierTypeRepository,
            RelationshipTypeRepository relationshipTypeRepository,
            PersonAttributeTypeRepository personAttributeTypeRepository,
            ConceptMapTypeRepository conceptMapTypeRepository) {
        this.userRepository = userRepository;
        this.personRepository = personRepository;
        this.privilegeRepository = privilegeRepository;
        this.roleRepository = roleRepository;
        this.fieldTypeRepository = fieldTypeRepository;
        this.conceptClassRepository = conceptClassRepository;
        this.conceptDatatypeRepository = conceptDatatypeRepository;
        this.encounterTypeRepository = encounterTypeRepository;
        this.encounterRoleRepository = encounterRoleRepository;
        this.orderTypeRepository = orderTypeRepository;
        this.visitTypeRepository = visitTypeRepository;
        this.patientIdentifierTypeRepository = patientIdentifierTypeRepository;
        this.relationshipTypeRepository = relationshipTypeRepository;
        this.personAttributeTypeRepository = personAttributeTypeRepository;
        this.conceptMapTypeRepository = conceptMapTypeRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        log.info("=== Démarrage du DataSeeder ===");
        
        try {
            // Étape 1 : Créer l'utilisateur système (requis pour les champs 'creator')
            Integer systemUserId = createSystemUser();
            
            // Étape 2 : Peupler les données de référence
            seedPrivileges(systemUserId);
            seedRoles(systemUserId);
            seedFieldTypes(systemUserId);
            seedConceptClasses(systemUserId);
            seedConceptDatatypes(systemUserId);
            seedEncounterTypes(systemUserId);
            seedEncounterRoles(systemUserId);
            seedOrderTypes(systemUserId);
            seedVisitTypes(systemUserId);
            seedPatientIdentifierTypes(systemUserId);
            seedRelationshipTypes(systemUserId);
            seedPersonAttributeTypes(systemUserId);
            seedConceptMapTypes(systemUserId);
            
            log.info("=== DataSeeder terminé avec succès ===");
        } catch (Exception e) {
            log.error("Erreur lors de l'exécution du DataSeeder", e);
            throw new RuntimeException("DataSeeder a échoué", e);
        }
    }

    /**
     * Crée l'utilisateur système (admin) qui servira de créateur pour les données de référence
     * Gère la dépendance circulaire : User → Person → User
     */
    private Integer createSystemUser() {
        // Vérifier si l'utilisateur système existe déjà
        if (userRepository.findByUsername("admin").isPresent()) {
            Integer userId = userRepository.findByUsername("admin").get().getUserId();
            log.info("Utilisateur système existe déjà (ID: {})", userId);
            return userId;
        }

        log.info("Création de l'utilisateur système...");
        
        // Créer la personne d'abord
        Person person = new Person();
        person.setGender("M");
        person.setCreator(null); // Sera mis à jour après création de l'utilisateur
        person.setDateCreated(LocalDateTime.now());
        person.setVoided(false);
        person = personRepository.save(person);
        log.info("Personne système créée (ID: {})", person.getPersonId());

        // Créer l'utilisateur
        User user = new User();
        user.setPerson(person);
        user.setUsername("admin");
        user.setSystemId("admin");
        user.setCreator(null); // Sera mis à jour ensuite
        user.setDateCreated(LocalDateTime.now());
        user.setRetired(false);
        user = userRepository.save(user);
        log.info("Utilisateur système créé (ID: {})", user.getUserId());

        // Mettre à jour les créateurs pour référencer l'utilisateur système
        person.setCreator(user.getUserId());
        personRepository.save(person);
        
        user.setCreator(user.getUserId());
        userRepository.save(user);
        
        log.info("Utilisateur système finalisé (ID: {})", user.getUserId());
        return user.getUserId();
    }

    /**
     * Peuple les privilèges système
     */
    private void seedPrivileges(Integer creatorId) {
        log.info("Peuplement des privilèges...");
        
        String[] privileges = {
            // Core privileges
            "View Patients", "Add Patients", "Edit Patients", "Delete Patients",
            "View Users", "Add Users", "Edit Users", "Delete Users",
            "View Encounters", "Add Encounters", "Edit Encounters", "Delete Encounters",
            "View Observations", "Add Observations", "Edit Observations", "Delete Observations",
            "View Orders", "Add Orders", "Edit Orders", "Delete Orders",
            "View Forms", "Add Forms", "Edit Forms", "Delete Forms",
            // System Administration
            "Manage Global Properties", "Manage Modules", "Manage Scheduler",
            "SQL Level Access", "System Administration"
        };

        int count = 0;
        for (String privilegeName : privileges) {
            if (privilegeRepository.findByPrivilege(privilegeName) == null) {
                Privilege privilege = new Privilege();
                privilege.setPrivilege(privilegeName);
                privilege.setDescription("Privilege pour " + privilegeName);
                privilege.setCreator(creatorId);
                privilege.setDateCreated(LocalDateTime.now());
                privilege.setRetired(false);
                privilegeRepository.save(privilege);
                count++;
            }
        }
        
        log.info("{} privilèges créés ({} déjà existants)", count, privileges.length - count);
    }

    /**
     * Peuple les rôles système avec leurs privilèges
     */
    private void seedRoles(Integer creatorId) {
        log.info("Peuplement des rôles...");
        
        int count = 0;
        
        // Rôle System Administrator (tous les privilèges)
        if (roleRepository.findByRole("System Administrator") == null) {
            Role admin = new Role();
            admin.setRole("System Administrator");
            admin.setDescription("Administrateur système avec tous les privilèges");
            admin.setCreator(creatorId);
            admin.setDateCreated(LocalDateTime.now());
            admin.setRetired(false);
            // Ajouter tous les privilèges
            admin.setPrivileges(new java.util.HashSet<>(privilegeRepository.findAll()));
            roleRepository.save(admin);
            count++;
        }

        // Rôle Provider (personnel médical)
        if (roleRepository.findByRole("Provider") == null) {
            Role provider = new Role();
            provider.setRole("Provider");
            provider.setDescription("Personnel médical");
            provider.setCreator(creatorId);
            provider.setDateCreated(LocalDateTime.now());
            provider.setRetired(false);
            roleRepository.save(provider);
            count++;
        }

        // Autres rôles...
        String[] otherRoles = {
            "Organizational: Registration Clerk",
            "Organizational: System Developer", 
            "Organizational: Doctor",
            "Organizational: Nurse"
        };

        for (String roleName : otherRoles) {
            if (roleRepository.findByRole(roleName) == null) {
                Role role = new Role();
                role.setRole(roleName);
                role.setDescription(roleName);
                role.setCreator(creatorId);
                role.setDateCreated(LocalDateTime.now());
                role.setRetired(false);
                roleRepository.save(role);
                count++;
            }
        }
        
        log.info("{} rôles créés", count);
    }

    // Les autres méthodes seed suivront le même pattern...

    private void seedFieldTypes(Integer creatorId) {
        log.info("Peuplement des types de champs...");
        
        String[][] fieldTypes = {
            {"Concept", "OpenMRS Concept", "false"},
            {"Database element", "Reference to a database column", "false"},
            {"Text", "Free text entry", "false"},
            {"Numeric", "Numeric value", "false"},
            {"Coded", "Coded value (dropdown)", "false"},
            {"Date", "Date picker", "false"},
            {"Boolean", "Yes/No checkbox", "false"},
            {"Section", "Form section header", "false"},
            {"Set", "Set of related fields", "true"}
        };
        
        int count = 0;
        for (String[] ft : fieldTypes) {
            if (fieldTypeRepository.findByName(ft[0]).isEmpty()) {
                FieldType fieldType = new FieldType();
                fieldType.setName(ft[0]);
                fieldType.setDescription(ft[1]);
                fieldType.setIsSet(Boolean.parseBoolean(ft[2]));
                fieldType.setCreator(creatorId);
                fieldType.setDateCreated(LocalDateTime.now());
                fieldType.setRetired(false);
                fieldTypeRepository.save(fieldType);
                count++;
            }
        }
        
        log.info("{} types de champs créés ({} déjà existants)", count, fieldTypes.length - count);
    }

    private void seedConceptClasses(Integer creatorId) {
        log.info("Peuplement des classes de concepts...");
        
        String[][] conceptClasses = {
            {"Test", "Acte de laboratoire ou examen"},
            {"Procedure", "Procédure médicale"},
            {"Drug", "Médicament"},
            {"Diagnosis", "Diagnostic médical"},
            {"Finding", "Observation clinique"},
            {"Anatomy", "Partie anatomique"},
            {"Question", "Question pour collecte de données"},
            {"LabSet", "Ensemble de tests de laboratoire"},
            {"ConvSet", "Ensemble de questions"},
            {"Misc", "Divers"},
            {"Symptom", "Symptôme"},
            {"Symptom/Finding", "Symptôme ou observation"},
            {"Specimen", "Échantillon biologique"},
            {"MedSet", "Ensemble de médicaments"}
        };
        
        int count = 0;
        for (String[] cc : conceptClasses) {
            if (conceptClassRepository.findByName(cc[0]).isEmpty()) {
                ConceptClass conceptClass = new ConceptClass();
                conceptClass.setName(cc[0]);
                conceptClass.setDescription(cc[1]);
                conceptClass.setCreator(creatorId);
                conceptClass.setDateCreated(LocalDateTime.now());
                conceptClass.setRetired(false);
                conceptClassRepository.save(conceptClass);
                count++;
            }
        }
        
        log.info("{} classes de concepts créées ({} déjà existantes)", count, conceptClasses.length - count);
    }

    private void seedConceptDatatypes(Integer creatorId) {
        log.info("Peuplement des types de données de concepts...");
        
        String[][] conceptDatatypes = {
            {"Numeric", "NM", "Valeur numérique"},
            {"Coded", "CWE", "Valeur codée"},
            {"Text", "ST", "Texte libre"},
            {"N/A", "ZZ", "Non applicable"},
            {"Document", "ED", "Document ou fichier"},
            {"Date", "DT", "Date"},
            {"Time", "TM", "Heure"},
            {"Datetime", "TS", "Date et heure"},
            {"Boolean", "BIT", "Booléen (Oui/Non)"},
            {"Rule", "ST", "Règle de décision"},
            {"Structured Numeric", "SN", "Numérique structuré"},
            {"Complex", "ED", "Données complexes"}
        };
        
        int count = 0;
        for (String[] cd : conceptDatatypes) {
            if (conceptDatatypeRepository.findByName(cd[0]).isEmpty()) {
                ConceptDatatype conceptDatatype = new ConceptDatatype();
                conceptDatatype.setName(cd[0]);
                conceptDatatype.setHl7Abbreviation(cd[1]);
                conceptDatatype.setDescription(cd[2]);
                conceptDatatype.setCreator(creatorId);
                conceptDatatype.setDateCreated(LocalDateTime.now());
                conceptDatatype.setRetired(false);
                conceptDatatypeRepository.save(conceptDatatype);
                count++;
            }
        }
        
        log.info("{} types de données créés ({} déjà existants)", count, conceptDatatypes.length - count);
    }

    private void seedEncounterTypes(Integer creatorId) {
        log.info("Peuplement des types d'encounters...");
        
        String[][] encounterTypes = {
            {"Consultation initiale", "Première consultation du patient"},
            {"Consultation de suivi", "Consultation de suivi"},
            {"Urgence", "Consultation d'urgence"},
            {"Vaccination", "Séance de vaccination"},
            {"Hospitalisation", "Admission en hospitalisation"},
            {"Sortie d'hôpital", "Sortie d'hospitalisation"},
            {"Consultation prénatale", "Suivi de grossesse"},
            {"Consultation postnatale", "Suivi post-accouchement"},
            {"Planning familial", "Consultation planning familial"},
            {"Dépistage VIH", "Test de dépistage VIH"},
            {"Suivi tuberculose", "Suivi patient tuberculeux"},
            {"Nutrition", "Consultation nutrition"}
        };
        
        int count = 0;
        for (String[] et : encounterTypes) {
            if (encounterTypeRepository.findByName(et[0]).isEmpty()) {
                EncounterType encounterType = new EncounterType();
                encounterType.setName(et[0]);
                encounterType.setDescription(et[1]);
                encounterType.setCreator(creatorId);
                encounterType.setDateCreated(LocalDateTime.now());
                encounterType.setRetired(false);
                encounterTypeRepository.save(encounterType);
                count++;
            }
        }
        
        log.info("{} types d'encounters créés ({} déjà existants)", count, encounterTypes.length - count);
    }

    private void seedEncounterRoles(Integer creatorId) {
        log.info("Peuplement des rôles d'encounters...");
        
        String[][] encounterRoles = {
            {"Attending Provider", "Médecin responsable du patient"},
            {"Consulting Provider", "Médecin consultant"},
            {"Nurse", "Infirmier(ère)"},
            {"Assistant Provider", "Assistant médical"},
            {"Pharmacist", "Pharmacien(ne)"},
            {"Lab Technician", "Technicien de laboratoire"},
            {"Unknown", "Rôle inconnu"}
        };
        
        int count = 0;
        for (String[] er : encounterRoles) {
            if (encounterRoleRepository.findByName(er[0]).isEmpty()) {
                EncounterRole encounterRole = new EncounterRole();
                encounterRole.setName(er[0]);
                encounterRole.setDescription(er[1]);
                encounterRole.setCreator(creatorId);
                encounterRole.setDateCreated(LocalDateTime.now());
                encounterRole.setRetired(false);
                encounterRoleRepository.save(encounterRole);
                count++;
            }
        }
        
        log.info("{} rôles d'encounters créés ({} déjà existants)", count, encounterRoles.length - count);
    }

    private void seedOrderTypes(Integer creatorId) {
        log.info("Peuplement des types de commandes...");
        
        String[][] orderTypes = {
            {"Drug Order", "Prescription de médicaments", "org.openmrs.DrugOrder"},
            {"Test Order", "Demande d'examen", "org.openmrs.TestOrder"},
            {"Referral", "Référence vers autre service", "org.openmrs.Order"}
        };
        
        int count = 0;
        for (String[] ot : orderTypes) {
            if (orderTypeRepository.findByName(ot[0]).isEmpty()) {
                OrderType orderType = new OrderType();
                orderType.setName(ot[0]);
                orderType.setDescription(ot[1]);
                orderType.setJavaClassName(ot[2]);
                orderType.setCreator(creatorId);
                orderType.setDateCreated(LocalDateTime.now());
                orderType.setRetired(false);
                orderTypeRepository.save(orderType);
                count++;
            }
        }
        
        log.info("{} types de commandes créés ({} déjà existants)", count, orderTypes.length - count);
    }

    private void seedVisitTypes(Integer creatorId) {
        log.info("Peuplement des types de visites...");
        
        String[][] visitTypes = {
            {"Outpatient", "Visite ambulatoire (pas d'admission)"},
            {"Inpatient", "Hospitalisation"},
            {"Emergency", "Urgence"},
            {"Home Visit", "Visite à domicile"}
        };
        
        int count = 0;
        for (String[] vt : visitTypes) {
            if (visitTypeRepository.findByName(vt[0]).isEmpty()) {
                VisitType visitType = new VisitType();
                visitType.setName(vt[0]);
                visitType.setDescription(vt[1]);
                visitType.setCreator(creatorId);
                visitType.setDateCreated(LocalDateTime.now());
                visitType.setRetired(false);
                visitTypeRepository.save(visitType);
                count++;
            }
        }
        
        log.info("{} types de visites créés ({} déjà existants)", count, visitTypes.length - count);
    }

    private void seedPatientIdentifierTypes(Integer creatorId) {
        log.info("Peuplement des types d'identifiants patients...");
        
        String[][] patientIdentifierTypes = {
            {"Numéro National", "Numéro d'identification national", null, "false", "false"},
            {"Numéro Hospitalier", "Numéro du dossier hospitalier", null, "false", "true"},
            {"Numéro Mutuelle", "Numéro d'assurance maladie", null, "false", "false"},
            {"Carte CSPS", "Numéro carte Centre de Santé", null, "false", "false"}
        };
        
        int count = 0;
        for (String[] pit : patientIdentifierTypes) {
            if (patientIdentifierTypeRepository.findByName(pit[0]).isEmpty()) {
                PatientIdentifierType type = new PatientIdentifierType();
                type.setName(pit[0]);
                type.setDescription(pit[1]);
                type.setFormat(pit[2]);
                type.setCheckDigit(Boolean.parseBoolean(pit[3]));
                type.setRequired(Boolean.parseBoolean(pit[4]));
                type.setCreator(creatorId);
                type.setDateCreated(LocalDateTime.now());
                type.setRetired(false);
                patientIdentifierTypeRepository.save(type);
                count++;
            }
        }
        
        log.info("{} types d'identifiants patients créés ({} déjà existants)", count, patientIdentifierTypes.length - count);
    }

    private void seedRelationshipTypes(Integer creatorId) {
        log.info("Peuplement des types de relations...");
        
        String[][] relationshipTypes = {
            {"Parent", "Enfant", "false", "0"},
            {"Conjoint(e)", "Conjoint(e)", "false", "0"},
            {"Frère/Sœur", "Frère/Sœur", "false", "0"},
            {"Tuteur", "Pupille", "false", "0"},
            {"Médecin", "Patient", "false", "0"},
            {"Contact d'urgence", "Patient", "false", "0"}
        };
        
        int count = 0;
        for (String[] rt : relationshipTypes) {
            // Vérifier si existe déjà (par aIsToB ET bIsToA)
            if (relationshipTypeRepository.findByAIsToB(rt[0]).isEmpty()) {
                RelationshipType type = new RelationshipType();
                type.setAIsToB(rt[0]);
                type.setBIsToA(rt[1]);
                type.setPreferred(Boolean.parseBoolean(rt[2]));
                type.setWeight(Integer.parseInt(rt[3]));
                type.setCreator(creatorId);
                type.setDateCreated(LocalDateTime.now());
                type.setRetired(false);
                relationshipTypeRepository.save(type);
                count++;
            }
        }
        
        log.info("{} types de relations créés ({} déjà existants)", count, relationshipTypes.length - count);
    }

    private void seedPersonAttributeTypes(Integer creatorId) {
        log.info("Peuplement des types d'attributs de personnes...");
        
        String[][] personAttributeTypes = {
            {"Téléphone", "Numéro de téléphone", "TEXT", "true"},
            {"Email", "Adresse e-mail", "TEXT", "true"},
            {"Profession", "Profession / Occupation", "TEXT", "false"},
            {"Groupe sanguin", "Groupe sanguin", "TEXT", "false"},
            {"Adresse", "Adresse complète", "TEXT", "true"},
            {"Ville", "Ville de résidence", "TEXT", "true"},
            {"Pays", "Pays de résidence", "TEXT", "false"}
        };
        
        int count = 0;
        for (String[] pat : personAttributeTypes) {
            if (personAttributeTypeRepository.findByName(pat[0]).isEmpty()) {
                PersonAttributeType type = new PersonAttributeType();
                type.setName(pat[0]);
                type.setDescription(pat[1]);
                type.setFormat(pat[2]);
                type.setSearchable(Boolean.parseBoolean(pat[3]));
                type.setCreator(creatorId);
                type.setDateCreated(LocalDateTime.now());
                type.setRetired(false);
                personAttributeTypeRepository.save(type);
                count++;
            }
        }
        
        log.info("{} types d'attributs de personnes créés ({} déjà existants)", count, personAttributeTypes.length - count);
    }

    private void seedConceptMapTypes(Integer creatorId) {
        log.info("Peuplement des types de mapping de concepts...");
        
        String[][] conceptMapTypes = {
            {"SAME-AS", "Les termes signifient la même chose", "false"},
            {"NARROWER-THAN", "Le terme de référence est plus spécifique", "false"},
            {"BROADER-THAN", "Le terme de référence est plus général", "false"},
            {"ASSOCIATED-WITH", "Les termes sont associés", "false"},
            {"MAPS-TO", "Mapping générique", "false"}
        };
        
        int count = 0;
        for (String[] cmt : conceptMapTypes) {
            if (conceptMapTypeRepository.findByName(cmt[0]).isEmpty()) {
                ConceptMapType type = new ConceptMapType();
                type.setName(cmt[0]);
                type.setDescription(cmt[1]);
                type.setIsHidden(Boolean.parseBoolean(cmt[2]));
                type.setCreator(creatorId);
                type.setDateCreated(LocalDateTime.now());
                type.setRetired(false);
                conceptMapTypeRepository.save(type);
                count++;
            }
        }
        
        log.info("{} types de mapping de concepts créés ({} déjà existants)", count, conceptMapTypes.length - count);
    }
}
