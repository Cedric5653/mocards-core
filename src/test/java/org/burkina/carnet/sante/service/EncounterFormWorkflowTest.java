package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de workflow complet: Form → Encounter → Obs
 * Teste le cycle de vie complet depuis la création d'un formulaire
 * jusqu'à la soumission et la gestion des données
 */
@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD) 
@Transactional
class EncounterFormWorkflowTest {

    @Autowired
    private EncounterService encounterService;

    @Autowired
    private FormService formService;

    @Autowired
    private FormRepository formRepository;

    @Autowired
    private FormFieldRepository formFieldRepository;

    @Autowired
    private FieldRepository fieldRepository;

    @Autowired
    private FieldTypeRepository fieldTypeRepository;

    @Autowired
    private EncounterTypeRepository encounterTypeRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private ConceptRepository conceptRepository;

    @Autowired
    private ConceptDatatypeRepository conceptDatatypeRepository;

    @Autowired
    private ConceptClassRepository conceptClassRepository;

    @Autowired
    private ObsRepository obsRepository;

    private EncounterType consultationEncounterType;
    private Patient testPatient;
    private Location testLocation;
    private FieldType numericFieldType;
    private FieldType textFieldType;
    private FieldType codedFieldType;
    private Concept temperatureConcept;
    private Concept symptomsConcept;
    private ConceptDatatype numericDatatype;
    private ConceptDatatype textDatatype;
    private ConceptClass findingClass;
    private ConceptClass symptomClass;

    @BeforeEach
    void setUp() {
        // Créer les datatypes et classes de concepts
        numericDatatype = new ConceptDatatype();
        numericDatatype.setName("Numeric");
        numericDatatype.setHl7Abbreviation("NM");
        numericDatatype = conceptDatatypeRepository.save(numericDatatype);

        textDatatype = new ConceptDatatype();
        textDatatype.setName("Text");
        textDatatype.setHl7Abbreviation("ST");
        textDatatype = conceptDatatypeRepository.save(textDatatype);

        findingClass = new ConceptClass();
        findingClass.setName("Finding");
        findingClass.setDescription("Clinical findings");
        findingClass = conceptClassRepository.save(findingClass);

        symptomClass = new ConceptClass();
        symptomClass.setName("Symptom");
        symptomClass.setDescription("Patient symptoms");
        symptomClass = conceptClassRepository.save(symptomClass);

        // Créer un type de rencontre
        consultationEncounterType = new EncounterType();
        consultationEncounterType.setName("Consultation");
        consultationEncounterType.setDescription("Consultation médicale");
        consultationEncounterType = encounterTypeRepository.save(consultationEncounterType);

        // Créer une personne et un patient
        Person person = new Person();
        person.setGender("M");
        person.setBirthdate(LocalDateTime.now().minusYears(30).toLocalDate());
        person.setCreator(1);
        person = personRepository.save(person);

        testPatient = new Patient();
        testPatient.setPerson(person);
        testPatient.setCreator(1);
        testPatient = patientRepository.save(testPatient);

        // Créer un lieu
        testLocation = new Location();
        testLocation.setName("Clinique Test");
        testLocation.setCreator(1);
        testLocation = locationRepository.save(testLocation);

        // Créer les types de champs
        numericFieldType = new FieldType();
        numericFieldType.setName("Numeric");
        numericFieldType.setCreator(1);
        numericFieldType = fieldTypeRepository.save(numericFieldType);

        textFieldType = new FieldType();
        textFieldType.setName("Text");
        textFieldType.setCreator(1);
        textFieldType = fieldTypeRepository.save(textFieldType);

        codedFieldType = new FieldType();
        codedFieldType.setName("Coded");
        codedFieldType.setCreator(1);
        codedFieldType = fieldTypeRepository.save(codedFieldType);

        // Créer des concepts
        temperatureConcept = new Concept();
        temperatureConcept.setDatatype(numericDatatype);
        temperatureConcept.setConceptClass(findingClass);
        temperatureConcept.setCreator(1);
        temperatureConcept = conceptRepository.save(temperatureConcept);

        symptomsConcept = new Concept();
        symptomsConcept.setDatatype(textDatatype);
        symptomsConcept.setConceptClass(symptomClass);
        symptomsConcept.setCreator(1);
        symptomsConcept = conceptRepository.save(symptomsConcept);
    }

    @Test
    void testCompleteFormSubmissionWorkflow() {
        // PHASE 1: Créer un formulaire avec des champs
        Form form = new Form();
        form.setName("Fiche de Consultation");
        form.setVersion("1.0");
        form.setEncounterType(consultationEncounterType);
        form.setPublished(true);
        form.setCreator(1);
        Form savedForm = formService.save(form);

        // Créer des champs
        Field temperatureField = new Field();
        temperatureField.setName("Température corporelle");
        temperatureField.setFieldType(numericFieldType);
        temperatureField.setConcept(temperatureConcept);
        temperatureField.setCreator(1);
        temperatureField = fieldRepository.save(temperatureField);

        Field symptomsField = new Field();
        symptomsField.setName("Symptômes observés");
        symptomsField.setFieldType(textFieldType);
        symptomsField.setConcept(symptomsConcept);
        symptomsField.setCreator(1);
        symptomsField = fieldRepository.save(symptomsField);

        // Lier les champs au formulaire
        FormField formField1 = new FormField();
        formField1.setForm(savedForm);
        formField1.setField(temperatureField);
        formField1.setFieldNumber(1);
        formField1.setRequired(true);
        formField1.setCreator(1);
        formFieldRepository.save(formField1);

        FormField formField2 = new FormField();
        formField2.setForm(savedForm);
        formField2.setField(symptomsField);
        formField2.setFieldNumber(2);
        formField2.setRequired(false);
        formField2.setCreator(1);
        formFieldRepository.save(formField2);

        // PHASE 2: Soumettre une rencontre avec des observations
        Encounter encounter = new Encounter();
        encounter.setPatient(testPatient);
        encounter.setEncounterType(consultationEncounterType);
        encounter.setLocation(testLocation);
        encounter.setFormId(savedForm.getFormId());
        encounter.setEncounterDatetime(LocalDateTime.now());
        encounter.setCreator(1);

        // Créer les observations correspondant aux champs du formulaire
        List<Obs> obsList = new ArrayList<>();

        // Obs 1: Température = 38.5°C
        Obs tempObs = new Obs();
        tempObs.setPerson(testPatient.getPerson());
        tempObs.setConcept(temperatureConcept);
        tempObs.setValueNumeric(38.5);
        tempObs.setObsDatetime(LocalDateTime.now());
        tempObs.setCreator(1);
        obsList.add(tempObs);

        // Obs 2: Symptômes = "Fièvre et toux"
        Obs symptomsObs = new Obs();
        symptomsObs.setPerson(testPatient.getPerson());
        symptomsObs.setConcept(symptomsConcept);
        symptomsObs.setValueText("Fièvre et toux");
        symptomsObs.setObsDatetime(LocalDateTime.now());
        symptomsObs.setCreator(1);
        obsList.add(symptomsObs);

        // Créer l'encounter avec les obs
        Encounter savedEncounter = encounterService.createEncounterWithObs(encounter, obsList);

        // PHASE 3: Vérifier que tout est créé correctement
        assertNotNull(savedEncounter);
        assertNotNull(savedEncounter.getEncounterId());
        assertEquals(savedForm.getFormId(), savedEncounter.getFormId());
        assertEquals(testPatient.getPatientId(), savedEncounter.getPatient().getPatientId());

        // Vérifier les observations
        List<Obs> savedObs = encounterService.getEncounterObs(savedEncounter.getEncounterId());
        assertEquals(2, savedObs.size());

        // Vérifier l'obs de température
        Obs savedTempObs = savedObs.stream()
                .filter(o -> o.getConcept().getConceptId().equals(temperatureConcept.getConceptId()))
                .findFirst()
                .orElse(null);
        assertNotNull(savedTempObs);
        assertEquals(38.5, savedTempObs.getValueNumeric());
        assertEquals(savedEncounter.getEncounterId(), savedTempObs.getEncounter().getEncounterId());

        // Vérifier l'obs de symptômes
        Obs savedSymptomsObs = savedObs.stream()
                .filter(o -> o.getConcept().getConceptId().equals(symptomsConcept.getConceptId()))
                .findFirst()
                .orElse(null);
        assertNotNull(savedSymptomsObs);
        assertEquals("Fièvre et toux", savedSymptomsObs.getValueText());
    }

    @Test
    void testVoidEncounterCascadesToObs() {
        // GIVEN - Créer une rencontre avec des observations
        Encounter encounter = new Encounter();
        encounter.setPatient(testPatient);
        encounter.setEncounterType(consultationEncounterType);
        encounter.setLocation(testLocation);
        encounter.setEncounterDatetime(LocalDateTime.now());
        encounter.setCreator(1);

        List<Obs> obsList = new ArrayList<>();
        Obs obs1 = new Obs();
        obs1.setPerson(testPatient.getPerson());
        obs1.setConcept(temperatureConcept);
        obs1.setValueNumeric(37.2);
        obs1.setObsDatetime(LocalDateTime.now());
        obs1.setCreator(1);
        obsList.add(obs1);

        Obs obs2 = new Obs();
        obs2.setPerson(testPatient.getPerson());
        obs2.setConcept(symptomsConcept);
        obs2.setValueText("Aucun symptôme");
        obs2.setObsDatetime(LocalDateTime.now());
        obs2.setCreator(1);
        obsList.add(obs2);

        Encounter savedEncounter = encounterService.createEncounterWithObs(encounter, obsList);

        // WHEN - Voider la rencontre
        String voidReason = "Données saisies par erreur";
        Encounter voidedEncounter = encounterService.voidEncounter(savedEncounter.getEncounterId(), voidReason);

        // THEN - Vérifier que l'encounter et toutes ses obs sont voidées
        assertNotNull(voidedEncounter);
        assertTrue(voidedEncounter.getVoided());
        assertEquals(voidReason, voidedEncounter.getVoidReason());

        // Toutes les observations doivent être voidées
        List<Obs> voidedObs = obsRepository.findByEncounterEncounterId(savedEncounter.getEncounterId());
        assertEquals(2, voidedObs.size());
        assertTrue(voidedObs.stream().allMatch(Obs::getVoided));
        assertTrue(voidedObs.stream().allMatch(o -> o.getVoidReason().contains(voidReason)));
    }

    @Test
    void testUnvoidEncounterCascadesToObs() {
        // GIVEN - Créer une rencontre voidée
        Encounter encounter = new Encounter();
        encounter.setPatient(testPatient);
        encounter.setEncounterType(consultationEncounterType);
        encounter.setLocation(testLocation);
        encounter.setEncounterDatetime(LocalDateTime.now());
        encounter.setCreator(1);

        List<Obs> obsList = new ArrayList<>();
        Obs obs = new Obs();
        obs.setPerson(testPatient.getPerson());
        obs.setConcept(temperatureConcept);
        obs.setValueNumeric(36.8);
        obs.setObsDatetime(LocalDateTime.now());
        obs.setCreator(1);
        obsList.add(obs);

        Encounter savedEncounter = encounterService.createEncounterWithObs(encounter, obsList);
        encounterService.voidEncounter(savedEncounter.getEncounterId(), "Test void");

        // WHEN - Unvoider la rencontre
        Encounter unvoidedEncounter = encounterService.unvoidEncounter(savedEncounter.getEncounterId());

        // THEN - Vérifier que l'encounter et ses obs sont restaurées
        assertNotNull(unvoidedEncounter);
        assertFalse(unvoidedEncounter.getVoided());
        assertNull(unvoidedEncounter.getVoidReason());

        // Toutes les observations doivent être restaurées
        List<Obs> unvoidedObs = obsRepository.findByEncounterEncounterId(savedEncounter.getEncounterId());
        assertEquals(1, unvoidedObs.size());
        assertFalse(unvoidedObs.get(0).getVoided());
        assertNull(unvoidedObs.get(0).getVoidReason());
    }

    @Test
    void testPatientEncounterHistory() {
        // GIVEN - Créer plusieurs rencontres pour un patient
        Encounter encounter1 = new Encounter();
        encounter1.setPatient(testPatient);
        encounter1.setEncounterType(consultationEncounterType);
        encounter1.setLocation(testLocation);
        encounter1.setEncounterDatetime(LocalDateTime.now().minusDays(7));
        encounter1.setCreator(1);
        encounterService.save(encounter1);

        Encounter encounter2 = new Encounter();
        encounter2.setPatient(testPatient);
        encounter2.setEncounterType(consultationEncounterType);
        encounter2.setLocation(testLocation);
        encounter2.setEncounterDatetime(LocalDateTime.now().minusDays(3));
        encounter2.setCreator(1);
        encounterService.save(encounter2);

        Encounter encounter3 = new Encounter();
        encounter3.setPatient(testPatient);
        encounter3.setEncounterType(consultationEncounterType);
        encounter3.setLocation(testLocation);
        encounter3.setEncounterDatetime(LocalDateTime.now());
        encounter3.setCreator(1);
        encounterService.save(encounter3);

        // WHEN - Récupérer l'historique du patient
        List<Encounter> patientEncounters = encounterService.findByPatientId(testPatient.getPatientId());

        // THEN - Toutes les rencontres doivent être récupérées
        assertNotNull(patientEncounters);
        assertEquals(3, patientEncounters.size());
        assertTrue(patientEncounters.stream()
                .allMatch(e -> e.getPatient().getPatientId().equals(testPatient.getPatientId())));
    }

    @Test
    void testUpdateObsInEncounter() {
        // GIVEN - Créer une rencontre avec une observation
        Encounter encounter = new Encounter();
        encounter.setPatient(testPatient);
        encounter.setEncounterType(consultationEncounterType);
        encounter.setLocation(testLocation);
        encounter.setEncounterDatetime(LocalDateTime.now());
        encounter.setCreator(1);

        List<Obs> obsList = new ArrayList<>();
        Obs obs = new Obs();
        obs.setPerson(testPatient.getPerson());
        obs.setConcept(temperatureConcept);
        obs.setValueNumeric(37.5);
        obs.setObsDatetime(LocalDateTime.now());
        obs.setCreator(1);
        obsList.add(obs);

        Encounter savedEncounter = encounterService.createEncounterWithObs(encounter, obsList);
        List<Obs> savedObs = encounterService.getEncounterObs(savedEncounter.getEncounterId());
        Obs obsToUpdate = savedObs.get(0);

        // WHEN - Modifier la valeur de l'observation
        obsToUpdate.setValueNumeric(38.2);
        obsToUpdate.setComment("Température corrigée après vérification");
        Obs updatedObs = encounterService.updateObs(obsToUpdate);

        // THEN - Vérifier que la modification est persistée
        assertNotNull(updatedObs);
        assertEquals(38.2, updatedObs.getValueNumeric());
        assertEquals("Température corrigée après vérification", updatedObs.getComment());

        // Vérifier via une nouvelle requête
        Obs reloadedObs = encounterService.findObsById(obsToUpdate.getObsId()).orElse(null);
        assertNotNull(reloadedObs);
        assertEquals(38.2, reloadedObs.getValueNumeric());
    }

    @Test
    void testObsGroupsWorkflow() {
        // GIVEN - Créer une rencontre avec des observations groupées
        Encounter encounter = new Encounter();
        encounter.setPatient(testPatient);
        encounter.setEncounterType(consultationEncounterType);
        encounter.setLocation(testLocation);
        encounter.setEncounterDatetime(LocalDateTime.now());
        encounter.setCreator(1);
        Encounter savedEncounter = encounterService.save(encounter);

        // Créer un obs groupe (parent)
        Obs groupObs = new Obs();
        groupObs.setPerson(testPatient.getPerson());
        groupObs.setConcept(symptomsConcept);
        groupObs.setEncounter(savedEncounter);
        groupObs.setObsDatetime(LocalDateTime.now());
        groupObs.setCreator(1);
        Obs savedGroupObs = obsRepository.save(groupObs);

        // Créer des obs membres du groupe
        Obs member1 = new Obs();
        member1.setPerson(testPatient.getPerson());
        member1.setConcept(temperatureConcept);
        member1.setValueNumeric(38.0);
        member1.setEncounter(savedEncounter);
        member1.setObsGroup(savedGroupObs);
        member1.setObsDatetime(LocalDateTime.now());
        member1.setCreator(1);
        obsRepository.save(member1);

        Obs member2 = new Obs();
        member2.setPerson(testPatient.getPerson());
        member2.setConcept(temperatureConcept);
        member2.setValueNumeric(37.5);
        member2.setEncounter(savedEncounter);
        member2.setObsGroup(savedGroupObs);
        member2.setObsDatetime(LocalDateTime.now());
        member2.setCreator(1);
        obsRepository.save(member2);

        // WHEN - Récupérer les membres du groupe
        List<Obs> groupMembers = encounterService.getObsGroupMembers(savedGroupObs.getObsId());

        // THEN - Vérifier la structure du groupe
        assertNotNull(groupMembers);
        assertEquals(2, groupMembers.size());
        assertTrue(groupMembers.stream()
                .allMatch(o -> o.getObsGroup().getObsId().equals(savedGroupObs.getObsId())));
    }
}
