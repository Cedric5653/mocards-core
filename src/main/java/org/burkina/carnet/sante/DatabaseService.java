package org.burkina.carnet.sante;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;

/**
 * Service pour gérer la création de base de données
 */
@Service
public class DatabaseService {

    /**
     * Crée la base de données MySQL et les tables de base
     */
    public boolean createMySQLDatabase(String host, String port, String dbname, 
                                       String username, String password) {
        try {
            // Connexion au serveur MySQL (sans spécifier la base de données)
            String connectionUrl = String.format("jdbc:mysql://%s:%s?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true", 
                                                   host, port);
            
            System.out.println("Tentative de connexion à MySQL: " + connectionUrl);
            
            Connection connection = DriverManager.getConnection(connectionUrl, username, password);
            System.out.println("✓ Connexion au serveur MySQL réussie");
            
            // Créer la base de données si elle n'existe pas
            Statement statement = connection.createStatement();
            String createDbSql = "CREATE DATABASE IF NOT EXISTS " + dbname;
            statement.executeUpdate(createDbSql);
            System.out.println("✓ Base de données '" + dbname + "' créée ou déjà existante");
            
            // Sélectionner la nouvelle base de données
            statement.execute("USE " + dbname);
            
            // Désactiver temporairement les vérifications de clés étrangères pour éviter
            // des échecs liés à l'ordre de création des tables contenant des FK circulaires
            try {
                statement.execute("SET FOREIGN_KEY_CHECKS=0");
                System.out.println("ℹ️ Désactivation temporaire des FOREIGN_KEY_CHECKS pour la création des tables");
            } catch (SQLException e) {
                System.err.println("⚠️ Impossible de désactiver FOREIGN_KEY_CHECKS: " + e.getMessage());
            }

            // Créer les tables de base
            createTables(statement);

            // Ré-activer les vérifications de clés étrangères
            try {
                statement.execute("SET FOREIGN_KEY_CHECKS=1");
                System.out.println("ℹ️ FOREIGN_KEY_CHECKS réactivés");
            } catch (SQLException e) {
                System.err.println("⚠️ Impossible de réactiver FOREIGN_KEY_CHECKS: " + e.getMessage());
            }

            // Diagnostic: compter les tables réellement créées dans la base
            try {
                int tableCount = getTableCount(connection, dbname);
                System.out.println("✓ Tables présentes dans la base '" + dbname + "' : " + tableCount);
            } catch (SQLException e) {
                System.err.println("⚠️ Impossible de compter les tables: " + e.getMessage());
            }

            statement.close();
            connection.close();
            
            // Sauvegarder la configuration dans un fichier
            saveDatabaseConfiguration(host, port, dbname, username);
            
            System.out.println("✓ Configuration MySQL sauvegardée avec succès");
            return true;
            
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la création de la base MySQL: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Crée les tables de base dans la base de données (structure MOCARD complète)
     */
    private void createTables(Statement statement) throws SQLException {
        // Table person - Informations personnelles de base
        String createPersonTable = """
            CREATE TABLE IF NOT EXISTS person (
                person_id INT AUTO_INCREMENT PRIMARY KEY,
                gender VARCHAR(1),
                birthdate DATE,
                birthdate_estimated BOOLEAN DEFAULT FALSE,
                dead BOOLEAN DEFAULT FALSE,
                death_date DATETIME,
                cause_of_death INT,
                creator INT,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_person_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createPersonTable, "person");
        
        // Table person_name - Noms des personnes
        String createPersonNameTable = """
            CREATE TABLE IF NOT EXISTS person_name (
                person_name_id INT AUTO_INCREMENT PRIMARY KEY,
                person_id INT NOT NULL,
                preferred BOOLEAN DEFAULT FALSE,
                person_given_name VARCHAR(50),
                person_middle_name VARCHAR(50),
                person_family_name VARCHAR(50),
                person_family_name_prefix VARCHAR(50),
                person_family_name_suffix VARCHAR(50),
                degree VARCHAR(50),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_person_name_person (person_id),
                INDEX idx_person_name_uuid (uuid),
                FOREIGN KEY (person_id) REFERENCES person(person_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createPersonNameTable, "person_name");
        
        // Table users - Utilisateurs du système
        String createUsersTable = """
            CREATE TABLE IF NOT EXISTS users (
                user_id INT AUTO_INCREMENT PRIMARY KEY,
                system_id VARCHAR(50) UNIQUE NOT NULL,
                username VARCHAR(50) UNIQUE NOT NULL,
                password VARCHAR(255),
                salt VARCHAR(255),
                secret_question VARCHAR(255),
                secret_answer VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                person_id INT,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_users_username (username),
                INDEX idx_users_uuid (uuid),
                INDEX idx_users_person (person_id),
                FOREIGN KEY (person_id) REFERENCES person(person_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createUsersTable, "users");
        
        // Table patient - Patients (hérite de person)
        String createPatientTable = """
            CREATE TABLE IF NOT EXISTS patient (
                patient_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_identifier VARCHAR(50) UNIQUE NOT NULL,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_patient_identifier (patient_identifier),
                INDEX idx_patient_uuid (uuid),
                FOREIGN KEY (patient_id) REFERENCES person(person_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createPatientTable, "patient");
        
        // Table location - Lieux/Structures de santé
        String createLocationTable = """
            CREATE TABLE IF NOT EXISTS location (
                location_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) NOT NULL,
                description TEXT,
                address1 VARCHAR(255),
                address2 VARCHAR(255),
                city_village VARCHAR(255),
                state_province VARCHAR(255),
                postal_code VARCHAR(50),
                country VARCHAR(50),
                latitude VARCHAR(50),
                longitude VARCHAR(50),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                county_district VARCHAR(255),
                address3 VARCHAR(255),
                address4 VARCHAR(255),
                address5 VARCHAR(255),
                address6 VARCHAR(255),
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                parent_location INT,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_location_uuid (uuid),
                INDEX idx_location_name (name)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createLocationTable, "location");
        
        // Table encounter_type - Types de consultations
        String createEncounterTypeTable = """
            CREATE TABLE IF NOT EXISTS encounter_type (
                encounter_type_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(50) NOT NULL UNIQUE,
                description TEXT,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_encounter_type_name (name),
                INDEX idx_encounter_type_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createEncounterTypeTable, "encounter_type");
        
        // Table encounter - Consultations
        String createEncounterTable = """
            CREATE TABLE IF NOT EXISTS encounter (
                encounter_id INT AUTO_INCREMENT PRIMARY KEY,
                encounter_type INT NOT NULL,
                patient_id INT NOT NULL,
                location_id INT,
                form_id INT,
                encounter_datetime DATETIME NOT NULL,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_encounter_patient (patient_id),
                INDEX idx_encounter_uuid (uuid),
                INDEX idx_encounter_type (encounter_type),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
                FOREIGN KEY (encounter_type) REFERENCES encounter_type(encounter_type_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createEncounterTable, "encounter");
        
        // Table visit - Visites
        String createVisitTable = """
            CREATE TABLE IF NOT EXISTS visit (
                visit_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_id INT NOT NULL,
                visit_type INT,
                date_started DATETIME NOT NULL,
                date_stopped DATETIME,
                indication INT,
                location_id INT,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_visit_patient (patient_id),
                INDEX idx_visit_uuid (uuid),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createVisitTable, "visit");
        
        // Table concept_datatype - Types de données
        String createConceptDatatypeTable = """
            CREATE TABLE IF NOT EXISTS concept_datatype (
                concept_datatype_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) UNIQUE NOT NULL,
                hl7_abbreviation VARCHAR(3),
                description TEXT,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_concept_datatype_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createConceptDatatypeTable, "concept_datatype");
        
        // Table concept_class - Classes de concepts
        String createConceptClassTable = """
            CREATE TABLE IF NOT EXISTS concept_class (
                concept_class_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) UNIQUE NOT NULL,
                description TEXT,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_concept_class_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createConceptClassTable, "concept_class");
        
        // Table concept - Concepts principaux
        String createConceptTable = """
            CREATE TABLE IF NOT EXISTS concept (
                concept_id INT AUTO_INCREMENT PRIMARY KEY,
                datatype_id INT,
                class_id INT,
                is_set BOOLEAN DEFAULT FALSE,
                version VARCHAR(50),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_concept_uuid (uuid),
                FOREIGN KEY (datatype_id) REFERENCES concept_datatype(concept_datatype_id),
                FOREIGN KEY (class_id) REFERENCES concept_class(concept_class_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createConceptTable, "concept");
        
        // Table concept_name - Noms des concepts
        String createConceptNameTable = """
            CREATE TABLE IF NOT EXISTS concept_name (
                concept_name_id INT AUTO_INCREMENT PRIMARY KEY,
                concept_id INT NOT NULL,
                name VARCHAR(255) NOT NULL,
                locale VARCHAR(50) DEFAULT 'fr',
                locale_preferred BOOLEAN DEFAULT FALSE,
                concept_name_type VARCHAR(50) DEFAULT 'FULLY_SPECIFIED',
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_concept_name_concept (concept_id),
                INDEX idx_concept_name_uuid (uuid),
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createConceptNameTable, "concept_name");
        
        // Table concept_answer - Réponses possibles
        String createConceptAnswerTable = """
            CREATE TABLE IF NOT EXISTS concept_answer (
                concept_answer_id INT AUTO_INCREMENT PRIMARY KEY,
                concept_id INT NOT NULL,
                answer_concept INT NOT NULL,
                sort_weight DOUBLE,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_concept_answer_concept (concept_id),
                INDEX idx_concept_answer_uuid (uuid),
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (answer_concept) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createConceptAnswerTable, "concept_answer");
        
        // Table concept_set - Sets de concepts
        String createConceptSetTable = """
            CREATE TABLE IF NOT EXISTS concept_set (
                concept_set_id INT AUTO_INCREMENT PRIMARY KEY,
                concept_id INT,
                concept_set INT,
                sort_weight DOUBLE,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_concept_set_uuid (uuid),
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (concept_set) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createConceptSetTable, "concept_set");
        
        // Table obs - Observations médicales
        String createObsTable = """
            CREATE TABLE IF NOT EXISTS obs (
                obs_id INT AUTO_INCREMENT PRIMARY KEY,
                person_id INT NOT NULL,
                concept_id INT NOT NULL,
                encounter_id INT,
                location_id INT,
                obs_group_id INT,
                obs_datetime DATETIME NOT NULL,
                accession_number VARCHAR(255),
                value_coded INT,
                value_coded_name_id INT,
                value_group_id INT,
                value_datetime DATETIME,
                value_numeric DOUBLE,
                value_modifier VARCHAR(2),
                value_text TEXT,
                value_boolean BOOLEAN,
                comment TEXT,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_obs_person (person_id),
                INDEX idx_obs_concept (concept_id),
                INDEX idx_obs_encounter (encounter_id),
                INDEX idx_obs_location (location_id),
                INDEX idx_obs_group (obs_group_id),
                INDEX idx_obs_datetime (obs_datetime),
                INDEX idx_obs_uuid (uuid),
                FOREIGN KEY (person_id) REFERENCES person(person_id),
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id) ON DELETE SET NULL,
                FOREIGN KEY (location_id) REFERENCES location(location_id) ON DELETE SET NULL,
                FOREIGN KEY (obs_group_id) REFERENCES obs(obs_id) ON DELETE SET NULL,
                FOREIGN KEY (value_coded) REFERENCES concept(concept_id) ON DELETE SET NULL
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createObsTable, "obs");
        
        // Table orders - Ordres et prescriptions
        String createOrdersTable = """
            CREATE TABLE IF NOT EXISTS orders (
                order_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_id INT NOT NULL,
                encounter_id INT,
                orderer INT,
                order_type VARCHAR(50),
                concept_id INT NOT NULL,
                instructions TEXT,
                date_activated DATETIME NOT NULL,
                auto_expire_date DATETIME,
                scheduled_date DATETIME,
                date_stopped DATETIME,
                urgency VARCHAR(50) DEFAULT 'ROUTINE',
                comment_to_fulfiller TEXT,
                accession_number VARCHAR(255),
                order_number VARCHAR(255) UNIQUE,
                order_reason INT,
                order_reason_non_coded VARCHAR(255),
                action VARCHAR(50) DEFAULT 'NEW',
                sort_weight DOUBLE,
                previous_order_id INT,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_orders_patient (patient_id),
                INDEX idx_orders_encounter (encounter_id),
                INDEX idx_orders_concept (concept_id),
                INDEX idx_orders_orderer (orderer),
                INDEX idx_orders_number (order_number),
                INDEX idx_orders_uuid (uuid),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
                FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id) ON DELETE SET NULL,
                FOREIGN KEY (orderer) REFERENCES users(user_id) ON DELETE SET NULL,
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (order_reason) REFERENCES concept(concept_id) ON DELETE SET NULL,
                FOREIGN KEY (previous_order_id) REFERENCES orders(order_id) ON DELETE SET NULL
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createOrdersTable, "orders");
        
        // Table provider - Prescripteurs/Médecins
        String createProviderTable = """
            CREATE TABLE IF NOT EXISTS provider (
                provider_id INT AUTO_INCREMENT PRIMARY KEY,
                person_id INT,
                identifier VARCHAR(255) UNIQUE,
                name VARCHAR(255),
                role INT,
                speciality INT,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_provider_identifier (identifier),
                INDEX idx_provider_uuid (uuid),
                INDEX idx_provider_role (role),
                INDEX idx_provider_speciality (speciality),
                FOREIGN KEY (person_id) REFERENCES person(person_id) ON DELETE SET NULL,
                FOREIGN KEY (role) REFERENCES concept(concept_id) ON DELETE SET NULL,
                FOREIGN KEY (speciality) REFERENCES concept(concept_id) ON DELETE SET NULL
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createProviderTable, "provider");
        
        // Table drug - Médicaments
        String createDrugTable = """
            CREATE TABLE IF NOT EXISTS drug (
                drug_id INT AUTO_INCREMENT PRIMARY KEY,
                concept_id INT NOT NULL,
                name VARCHAR(255) UNIQUE NOT NULL,
                full_name TEXT,
                combination BOOLEAN DEFAULT FALSE,
                dosage_form INT,
                strength VARCHAR(255),
                minimum_daily_dose DOUBLE,
                maximum_daily_dose DOUBLE,
                dose_limit_units INT,
                description TEXT,
                ingredients VARCHAR(500),
                manufacturer VARCHAR(255),
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_drug_concept (concept_id),
                INDEX idx_drug_name (name),
                INDEX idx_drug_uuid (uuid),
                INDEX idx_drug_combination (combination),
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (dosage_form) REFERENCES concept(concept_id) ON DELETE SET NULL,
                FOREIGN KEY (dose_limit_units) REFERENCES concept(concept_id) ON DELETE SET NULL
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createDrugTable, "drug");
        
        // Table allergy - Allergies des patients
        String createAllergyTable = """
            CREATE TABLE IF NOT EXISTS allergy (
                allergy_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_id INT NOT NULL,
                encounter_id INT,
                allergen_concept_id INT NOT NULL,
                severity_concept_id INT,
                allergen_type_concept_id INT,
                reaction_concept_id INT,
                reaction_non_coded VARCHAR(255),
                comments VARCHAR(1024),
                date_onset DATETIME,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_allergy_patient (patient_id),
                INDEX idx_allergy_allergen (allergen_concept_id),
                INDEX idx_allergy_severity (severity_concept_id),
                INDEX idx_allergy_uuid (uuid),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
                FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id) ON DELETE SET NULL,
                FOREIGN KEY (allergen_concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (severity_concept_id) REFERENCES concept(concept_id) ON DELETE SET NULL,
                FOREIGN KEY (allergen_type_concept_id) REFERENCES concept(concept_id) ON DELETE SET NULL,
                FOREIGN KEY (reaction_concept_id) REFERENCES concept(concept_id) ON DELETE SET NULL
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createAllergyTable, "allergy");
        
        // Table person_address - Adresses des personnes
        String createPersonAddressTable = """
            CREATE TABLE IF NOT EXISTS person_address (
                person_address_id INT AUTO_INCREMENT PRIMARY KEY,
                person_id INT NOT NULL,
                preferred BOOLEAN DEFAULT FALSE,
                address1 VARCHAR(255),
                address2 VARCHAR(255),
                city_village VARCHAR(255),
                state_province VARCHAR(255),
                postal_code VARCHAR(50),
                country VARCHAR(50),
                latitude DOUBLE,
                longitude DOUBLE,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_person_address_person (person_id),
                INDEX idx_person_address_uuid (uuid),
                FOREIGN KEY (person_id) REFERENCES person(person_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createPersonAddressTable, "person_address");
        
        // Table person_attribute_type - Types d'attributs personnalisables
        String createPersonAttributeTypeTable = """
            CREATE TABLE IF NOT EXISTS person_attribute_type (
                person_attribute_type_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(50) NOT NULL UNIQUE,
                description TEXT,
                format VARCHAR(50),
                foreign_key INT,
                searchable BOOLEAN DEFAULT FALSE,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                edit_privilege VARCHAR(255),
                view_privilege VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_person_attribute_type_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createPersonAttributeTypeTable, "person_attribute_type");
        
        // Table person_attribute - Attributs personnalisables des personnes
        String createPersonAttributeTable = """
            CREATE TABLE IF NOT EXISTS person_attribute (
                person_attribute_id INT AUTO_INCREMENT PRIMARY KEY,
                person_id INT NOT NULL,
                person_attribute_type_id INT NOT NULL,
                `value` TEXT,
                preferred BOOLEAN DEFAULT FALSE,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_person_attribute_person (person_id),
                INDEX idx_person_attribute_type (person_attribute_type_id),
                INDEX idx_person_attribute_uuid (uuid),
                FOREIGN KEY (person_id) REFERENCES person(person_id),
                FOREIGN KEY (person_attribute_type_id) REFERENCES person_attribute_type(person_attribute_type_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createPersonAttributeTable, "person_attribute");
        
        // Table patient_identifier_type - Types d'identifiants
        String createPatientIdentifierTypeTable = """
            CREATE TABLE IF NOT EXISTS patient_identifier_type (
                patient_identifier_type_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(50) NOT NULL UNIQUE,
                description TEXT,
                format VARCHAR(255),
                check_digit BOOLEAN DEFAULT FALSE,
                validator VARCHAR(255),
                required BOOLEAN DEFAULT FALSE,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_patient_identifier_type_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createPatientIdentifierTypeTable, "patient_identifier_type");
        
        // Table patient_identifier - Identifiants des patients
        String createPatientIdentifierTable = """
            CREATE TABLE IF NOT EXISTS patient_identifier (
                patient_identifier_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_id INT NOT NULL,
                identifier_type INT NOT NULL,
                identifier VARCHAR(255) NOT NULL,
                preferred BOOLEAN DEFAULT FALSE,
                location_id INT,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_patient_identifier_patient (patient_id),
                INDEX idx_patient_identifier_type (identifier_type),
                INDEX idx_patient_identifier_uuid (uuid),
                UNIQUE KEY unique_identifier_type (identifier, identifier_type),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
                FOREIGN KEY (identifier_type) REFERENCES patient_identifier_type(patient_identifier_type_id),
                FOREIGN KEY (location_id) REFERENCES location(location_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createPatientIdentifierTable, "patient_identifier");
        
        // Table relationship_type - Types de relations
        String createRelationshipTypeTable = """
            CREATE TABLE IF NOT EXISTS relationship_type (
                relationship_type_id INT AUTO_INCREMENT PRIMARY KEY,
                a_is_to_b VARCHAR(50) NOT NULL,
                b_is_to_a VARCHAR(50) NOT NULL,
                preferred BOOLEAN DEFAULT FALSE,
                weight INT,
                description TEXT,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_relationship_type_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createRelationshipTypeTable, "relationship_type");
        
        // Table relationship - Relations entre personnes
        String createRelationshipTable = """
            CREATE TABLE IF NOT EXISTS relationship (
                relationship_id INT AUTO_INCREMENT PRIMARY KEY,
                person_a INT NOT NULL,
                person_b INT NOT NULL,
                relationship INT NOT NULL,
                start_date DATE,
                end_date DATE,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_relationship_person_a (person_a),
                INDEX idx_relationship_person_b (person_b),
                INDEX idx_relationship_type (relationship),
                INDEX idx_relationship_uuid (uuid),
                FOREIGN KEY (person_a) REFERENCES person(person_id),
                FOREIGN KEY (person_b) REFERENCES person(person_id),
                FOREIGN KEY (relationship) REFERENCES relationship_type(relationship_type_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createRelationshipTable, "relationship");
        
        // Table diagnosis - Diagnostics médicaux
        String createDiagnosisTable = """
            CREATE TABLE IF NOT EXISTS diagnosis (
                diagnosis_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_id INT NOT NULL,
                encounter_id INT,
                visit_id INT,
                diagnosis_coded INT,
                diagnosis_non_coded VARCHAR(255),
                confirmed BOOLEAN DEFAULT FALSE,
                primary_diagnosis BOOLEAN DEFAULT FALSE,
                `rank` INT,
                certainty VARCHAR(50),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_diagnosis_patient (patient_id),
                INDEX idx_diagnosis_encounter (encounter_id),
                INDEX idx_diagnosis_uuid (uuid),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
                FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id),
                FOREIGN KEY (visit_id) REFERENCES visit(visit_id),
                FOREIGN KEY (diagnosis_coded) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createDiagnosisTable, "diagnosis");
        
        // Table condition - Conditions médicales
        String createConditionTable = """
            CREATE TABLE IF NOT EXISTS `condition` (
                condition_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_id INT NOT NULL,
                encounter_id INT,
                condition_coded INT,
                condition_non_coded VARCHAR(255),
                clinical_status VARCHAR(50),
                verification_status VARCHAR(50),
                onset_date DATETIME,
                end_date DATETIME,
                recorded_by INT,
                recorded_date DATETIME,
                additional_detail TEXT,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_condition_patient (patient_id),
                INDEX idx_condition_encounter (encounter_id),
                INDEX idx_condition_uuid (uuid),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
                FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id),
                FOREIGN KEY (condition_coded) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createConditionTable, "condition");
        
        // Table visit_type - Types de visite
        String createVisitTypeTable = """
            CREATE TABLE IF NOT EXISTS visit_type (
                visit_type_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(50) NOT NULL UNIQUE,
                description TEXT,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_visit_type_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createVisitTypeTable, "visit_type");
        
        // Table encounter_role - Rôles dans les encounters
        String createEncounterRoleTable = """
            CREATE TABLE IF NOT EXISTS encounter_role (
                encounter_role_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(50) NOT NULL UNIQUE,
                description TEXT,
                retired BOOLEAN DEFAULT FALSE,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_encounter_role_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createEncounterRoleTable, "encounter_role");
        
        // Table encounter_provider - Prescripteurs associés aux encounters
        String createEncounterProviderTable = """
            CREATE TABLE IF NOT EXISTS encounter_provider (
                encounter_provider_id INT AUTO_INCREMENT PRIMARY KEY,
                encounter_id INT NOT NULL,
                provider_id INT NOT NULL,
                encounter_role_id INT NOT NULL,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_encounter_provider_encounter (encounter_id),
                INDEX idx_encounter_provider_provider (provider_id),
                INDEX idx_encounter_provider_role (encounter_role_id),
                INDEX idx_encounter_provider_uuid (uuid),
                FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id),
                FOREIGN KEY (provider_id) REFERENCES provider(provider_id),
                FOREIGN KEY (encounter_role_id) REFERENCES encounter_role(encounter_role_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createEncounterProviderTable, "encounter_provider");
        
        // Table order_group - Groupes d'ordres
        String createOrderGroupTable = """
            CREATE TABLE IF NOT EXISTS order_group (
                order_group_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_id INT NOT NULL,
                encounter_id INT NOT NULL,
                order_group_reason INT,
                parent_order_group INT,
                previous_order_group INT,
                sort_weight DOUBLE,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_order_group_patient (patient_id),
                INDEX idx_order_group_encounter (encounter_id),
                INDEX idx_order_group_uuid (uuid),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
                FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id),
                FOREIGN KEY (order_group_reason) REFERENCES concept(concept_id),
                FOREIGN KEY (parent_order_group) REFERENCES order_group(order_group_id),
                FOREIGN KEY (previous_order_group) REFERENCES order_group(order_group_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createOrderGroupTable, "order_group");
        
        // Table order_group_attribute - Attributs personnalisés pour OrderGroup
        String createOrderGroupAttributeTable = """
            CREATE TABLE IF NOT EXISTS order_group_attribute (
                order_group_attribute_id INT AUTO_INCREMENT PRIMARY KEY,
                order_group_id INT NOT NULL,
                attribute_type VARCHAR(50),
                `value` TEXT,
                preferred BOOLEAN DEFAULT FALSE,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_order_group_attribute_order_group (order_group_id),
                INDEX idx_order_group_attribute_uuid (uuid),
                FOREIGN KEY (order_group_id) REFERENCES order_group(order_group_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createOrderGroupAttributeTable, "order_group_attribute");
        
        // Table medication_dispense - Dispensation de médicaments
        String createMedicationDispenseTable = """
            CREATE TABLE IF NOT EXISTS medication_dispense (
                medication_dispense_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_id INT NOT NULL,
                encounter_id INT,
                concept_id INT NOT NULL,
                drug_id INT,
                location_id INT,
                dispenser_id INT,
                drug_order_id INT,
                status_concept_id INT NOT NULL,
                status_reason_concept_id INT,
                type_concept_id INT,
                quantity DOUBLE,
                quantity_units_concept_id INT,
                dose DOUBLE,
                dose_units_concept_id INT,
                route_concept_id INT,
                frequency_id INT,
                as_needed BOOLEAN,
                dosing_instructions TEXT,
                when_prepared DATETIME,
                when_handed_over DATETIME,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_medication_dispense_patient (patient_id),
                INDEX idx_medication_dispense_encounter (encounter_id),
                INDEX idx_medication_dispense_drug (drug_id),
                INDEX idx_medication_dispense_uuid (uuid),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
                FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id),
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (drug_id) REFERENCES drug(drug_id),
                FOREIGN KEY (location_id) REFERENCES location(location_id),
                FOREIGN KEY (dispenser_id) REFERENCES provider(provider_id),
                FOREIGN KEY (drug_order_id) REFERENCES drug_order(order_id),
                FOREIGN KEY (status_concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (status_reason_concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (type_concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (quantity_units_concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (dose_units_concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (route_concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (frequency_id) REFERENCES order_frequency(order_frequency_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createMedicationDispenseTable, "medication_dispense");
        
        // Table order_type - Types d'ordres
        String createOrderTypeTable = """
            CREATE TABLE IF NOT EXISTS order_type (
                order_type_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(50) NOT NULL UNIQUE,
                description TEXT,
                java_class_name VARCHAR(255),
                parent INT,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_order_type_uuid (uuid),
                FOREIGN KEY (parent) REFERENCES order_type(order_type_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createOrderTypeTable, "order_type");
        
        // Table order_frequency - Fréquences d'administration
        String createOrderFrequencyTable = """
            CREATE TABLE IF NOT EXISTS order_frequency (
                order_frequency_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(50) NOT NULL UNIQUE,
                description TEXT,
                frequency_per_day DOUBLE,
                concept_id INT,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_order_frequency_uuid (uuid),
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createOrderFrequencyTable, "order_frequency");
        
        // Table concept_source - Sources de concepts
        String createConceptSourceTable = """
            CREATE TABLE IF NOT EXISTS concept_source (
                concept_source_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(50) NOT NULL UNIQUE,
                description TEXT,
                hl7_code VARCHAR(50),
                unique_id VARCHAR(250) UNIQUE,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_concept_source_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createConceptSourceTable, "concept_source");
        
        // Table program - Programmes de soins
        String createProgramTable = """
            CREATE TABLE IF NOT EXISTS program (
                program_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(100) NOT NULL UNIQUE,
                description TEXT,
                concept_id INT NOT NULL,
                outcomes_concept_id INT,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_program_uuid (uuid),
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id),
                FOREIGN KEY (outcomes_concept_id) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createProgramTable, "program");
        
        // Table patient_program - Enrôlement dans des programmes
        String createPatientProgramTable = """
            CREATE TABLE IF NOT EXISTS patient_program (
                patient_program_id INT AUTO_INCREMENT PRIMARY KEY,
                patient_id INT NOT NULL,
                program_id INT NOT NULL,
                location_id INT,
                date_enrolled DATETIME,
                date_completed DATETIME,
                outcome_concept_id INT,
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_patient_program_patient (patient_id),
                INDEX idx_patient_program_program (program_id),
                INDEX idx_patient_program_uuid (uuid),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
                FOREIGN KEY (program_id) REFERENCES program(program_id),
                FOREIGN KEY (location_id) REFERENCES location(location_id),
                FOREIGN KEY (outcome_concept_id) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createPatientProgramTable, "patient_program");
        
        // Table order_set - Ensembles d'ordres
        String createOrderSetTable = """
            CREATE TABLE IF NOT EXISTS order_set (
                order_set_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) NOT NULL,
                description TEXT,
                operator VARCHAR(50) NOT NULL DEFAULT 'ANY',
                category_concept_id INT,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_order_set_uuid (uuid),
                FOREIGN KEY (category_concept_id) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createOrderSetTable, "order_set");
        
        // Table order_set_member - Membres d'un ensemble d'ordres
        String createOrderSetMemberTable = """
            CREATE TABLE IF NOT EXISTS order_set_member (
                order_set_member_id INT AUTO_INCREMENT PRIMARY KEY,
                order_set_id INT NOT NULL,
                order_type_id INT,
                concept_id INT,
                order_template TEXT,
                order_template_type VARCHAR(255),
                sort_weight DOUBLE,
                retired BOOLEAN DEFAULT FALSE,
                retired_by INT,
                date_retired DATETIME,
                retire_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_order_set_member_order_set (order_set_id),
                INDEX idx_order_set_member_uuid (uuid),
                FOREIGN KEY (order_set_id) REFERENCES order_set(order_set_id),
                FOREIGN KEY (order_type_id) REFERENCES order_type(order_type_id),
                FOREIGN KEY (concept_id) REFERENCES concept(concept_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createOrderSetMemberTable, "order_set_member");
        
        // Table cohort - Cohortes de patients
        String createCohortTable = """
            CREATE TABLE IF NOT EXISTS cohort (
                cohort_id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) NOT NULL UNIQUE,
                description TEXT,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                changed_by INT,
                date_changed DATETIME,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_cohort_uuid (uuid)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
    executeCreate(statement, createCohortTable, "cohort");
        
        // Table cohort_membership - Membres d'une cohorte
        String createCohortMembershipTable = """
            CREATE TABLE IF NOT EXISTS cohort_membership (
                cohort_membership_id INT AUTO_INCREMENT PRIMARY KEY,
                cohort_id INT NOT NULL,
                patient_id INT NOT NULL,
                start_date DATETIME,
                end_date DATETIME,
                voided BOOLEAN DEFAULT FALSE,
                voided_by INT,
                date_voided DATETIME,
                void_reason VARCHAR(255),
                creator INT NOT NULL,
                date_created DATETIME NOT NULL,
                uuid CHAR(38) NOT NULL UNIQUE,
                INDEX idx_cohort_membership_cohort (cohort_id),
                INDEX idx_cohort_membership_patient (patient_id),
                INDEX idx_cohort_membership_uuid (uuid),
                FOREIGN KEY (cohort_id) REFERENCES cohort(cohort_id),
                FOREIGN KEY (patient_id) REFERENCES patient(patient_id)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
            """;
        
        executeCreate(statement, createCohortMembershipTable, "cohort_membership");
        if (creationErrors.isEmpty()) {
            System.out.println("✓ Toutes les tables créées avec succès");
        } else {
            System.err.println("⚠️ Certaines tables n'ont pas pu être créées:");
            creationErrors.forEach((k, v) -> System.err.println(" - " + k + ": " + v));
        }
    }

    // Map to keep track of creation errors per table
    private final java.util.Map<String, String> creationErrors = new java.util.LinkedHashMap<>();

    /**
     * Retourne le nombre de tables présentes dans la base de données spécifiée.
     */
    private int getTableCount(Connection connection, String dbname) throws SQLException {
        String sql = "SELECT COUNT(*) FROM information_schema.tables WHERE table_schema = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, dbname);
            try (java.sql.ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    /**
     * Helper to execute a CREATE statement and capture per-table errors without aborting full setup.
     */
    private void executeCreate(Statement statement, String sql, String tableName) {
        try {
            statement.executeUpdate(sql);
            System.out.println("✓ Table '" + tableName + "' créée");
        } catch (SQLException e) {
            String msg = e.getMessage();
            System.err.println("✗ Erreur lors de la création de la table '" + tableName + "': " + msg);
            creationErrors.put(tableName, msg);
        }
    }
    
    /**
     * Sauvegarde la configuration de la base de données
     */
    private void saveDatabaseConfiguration(String host, String port, String dbname, String username) {
        // TODO: Enregistrer cette configuration dans un fichier de configuration
        // Pour l'instant, on affiche juste les informations
        System.out.println("\n======================================");
        System.out.println("Configuration MySQL sauvegardée:");
        System.out.println("Host: " + host);
        System.out.println("Port: " + port);
        System.out.println("Database: " + dbname);
        System.out.println("Username: " + username);
        System.out.println("======================================\n");
    }
    
    /**
     * Test la connexion à une base de données MySQL
     */
    public boolean testMySQLConnection(String host, String port, String dbname,
                                       String username, String password) {
        try {
            String connectionUrl = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true", 
                                                   host, port, dbname);
            Connection connection = DriverManager.getConnection(connectionUrl, username, password);
            connection.close();
            System.out.println("✓ Test de connexion MySQL réussi");
            return true;
        } catch (SQLException e) {
            System.err.println("✗ Test de connexion MySQL échoué: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Crée un utilisateur dans la base de données
     */
    public boolean createUser(String host, String port, String dbname, String dbUsername, 
                              String dbPassword, String username, String password, String email) {
        String connectionUrl = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true", 
                                               host, port, dbname);
        
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("Tentative de création de l'utilisateur admin dans MySQL");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  URL: " + connectionUrl);
        System.out.println("  DB Username: " + dbUsername);
        System.out.println("  DB Password length: " + (dbPassword != null ? dbPassword.length() : 0));
        System.out.println("  DB Password is empty: " + (dbPassword == null || dbPassword.isEmpty()));
        System.out.println("  Admin Username: " + username);
        System.out.println("  Admin Email: " + email);
        
        // Si le mot de passe est vide ou null, utiliser une chaîne vide
        String actualPassword = (dbPassword == null || dbPassword.isEmpty() || dbPassword.trim().isEmpty()) ? "" : dbPassword;
        
        Connection connection = null;
        boolean connectionSucceeded = false;
        
        // Tentative 1 : avec le mot de passe fourni
        try {
            System.out.println("→ Tentative 1: connexion avec le mot de passe fourni (" + 
                             (actualPassword.isEmpty() ? "vide" : actualPassword.length() + " caractères") + ")");
            connection = DriverManager.getConnection(connectionUrl, dbUsername, actualPassword);
            connectionSucceeded = true;
            System.out.println("✓ Connexion réussie avec le mot de passe fourni");
        } catch (SQLException e) {
            System.err.println("✗ Tentative 1 échouée: " + e.getMessage());
            
            // Tentative 2 : si le mot de passe fourni n'était pas vide, essayer avec un mot de passe vide
            // (utile pour les installations MySQL locales où root n'a pas de mot de passe)
            if (!actualPassword.isEmpty()) {
                try {
                    System.out.println("→ Tentative 2 (fallback): connexion SANS mot de passe");
                    connection = DriverManager.getConnection(connectionUrl, dbUsername, "");
                    connectionSucceeded = true;
                    System.out.println("✓ Connexion réussie SANS mot de passe (root sans password)");
                    System.out.println("⚠️  ATTENTION: Votre MySQL root n'a pas de mot de passe configuré!");
                } catch (SQLException e2) {
                    System.err.println("✗ Tentative 2 échouée également: " + e2.getMessage());
                }
            }
            
            // Si les deux tentatives ont échoué, retourner false
            if (!connectionSucceeded) {
                System.err.println("═══════════════════════════════════════════════════════════");
                System.err.println("✗ ÉCHEC: Impossible de se connecter à MySQL avec les identifiants fournis");
                System.err.println("  Vérifiez que:");
                System.err.println("  1. MySQL est démarré");
                System.err.println("  2. Le nom d'utilisateur '" + dbUsername + "' existe");
                System.err.println("  3. Le mot de passe est correct");
                System.err.println("  4. L'utilisateur a les droits INSERT sur la base '" + dbname + "'");
                System.err.println("═══════════════════════════════════════════════════════════");
                return false;
            }
        }
        
        // Connexion réussie, procéder à la création de l'utilisateur
        try {
            // Forcer autocommit pour s'assurer que l'INSERT est persisté immédiatement
            connection.setAutoCommit(true);
            System.out.println("ℹ️  Connection autocommit: " + connection.getAutoCommit());
            
            // Hasher le mot de passe
            PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
            String hashedPassword = passwordEncoder.encode(password);

            // Générer des valeurs pour les colonnes requises
            String systemId = username + "-" + UUID.randomUUID().toString().substring(0,8);
            String uuid = UUID.randomUUID().toString();

            // Insérer l'utilisateur dans les colonnes existantes de la table `users`
            String insertUserSql = """
                INSERT INTO users (system_id, username, password, creator, date_created, uuid)
                VALUES (?, ?, ?, ?, NOW(), ?)
                """;

            PreparedStatement preparedStatement = connection.prepareStatement(insertUserSql);
            preparedStatement.setString(1, systemId);
            preparedStatement.setString(2, username);
            preparedStatement.setString(3, hashedPassword);
            preparedStatement.setInt(4, 1); // creator = 1 (system/admin)
            preparedStatement.setString(5, uuid);

            System.out.println("→ Exécution de l'INSERT dans la table users...");
            System.out.println("  system_id: " + systemId);
            System.out.println("  username: " + username);
            System.out.println("  uuid: " + uuid);
            
            int rowsAffected = 0;
            try {
                rowsAffected = preparedStatement.executeUpdate();
                System.out.println("✓ INSERT exécuté: " + rowsAffected + " ligne(s) insérée(s)");
            } catch (SQLException insertEx) {
                System.err.println("✗ SQLException during INSERT:");
                System.err.println("  SQLState: " + insertEx.getSQLState());
                System.err.println("  ErrorCode: " + insertEx.getErrorCode());
                System.err.println("  Message: " + insertEx.getMessage());
                insertEx.printStackTrace();
                preparedStatement.close();
                connection.close();
                System.err.println("═══════════════════════════════════════════════════════════");
                return false;
            }
            
            // Vérifier explicitement la présence de l'utilisateur après insertion
            System.out.println("→ Vérification de l'insertion...");
            PreparedStatement checkStmt = connection.prepareStatement("SELECT user_id, username FROM users WHERE username = ?");
            checkStmt.setString(1, username);
            var rs = checkStmt.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt("user_id");
                String uname = rs.getString("username");
                System.out.println("✓ SUCCÈS: Utilisateur trouvé en base");
                System.out.println("  user_id: " + userId);
                System.out.println("  username: " + uname);
            } else {
                System.err.println("✗ ERREUR: Utilisateur non trouvé après insertion!");
                System.err.println("  username recherché: '" + username + "'");
            }
            rs.close();
            checkStmt.close();
            preparedStatement.close();
            connection.close();

            System.out.println("═══════════════════════════════════════════════════════════");
            
            if (rowsAffected > 0) {
                return true;
            } else {
                System.err.println("✗ Aucune ligne insérée dans la table users");
                return false;
            }
            
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la création de l'utilisateur: " + e.getMessage());
            e.printStackTrace();
            try { if (connection != null) connection.close(); } catch (Exception ignored) {}
            System.err.println("═══════════════════════════════════════════════════════════");
            return false;
        }
    }
}

