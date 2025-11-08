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

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests d'intégration pour FormService
 * Teste les workflows complets: création, publication, retirement, duplication
 */
@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD) 
@Transactional
class FormServiceIntegrationTest {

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

    private FieldType textFieldType;
    private FieldType numericFieldType;
    private FieldType codedFieldType;
    private EncounterType consultationEncounterType;

    @BeforeEach
    void setUp() {
        // Créer les types de champs
        textFieldType = new FieldType();
        textFieldType.setName("Text");
        textFieldType.setCreator(1);
        textFieldType = fieldTypeRepository.save(textFieldType);

        numericFieldType = new FieldType();
        numericFieldType.setName("Numeric");
        numericFieldType.setCreator(1);
        numericFieldType = fieldTypeRepository.save(numericFieldType);

        codedFieldType = new FieldType();
        codedFieldType.setName("Coded");
        codedFieldType.setCreator(1);
        codedFieldType = fieldTypeRepository.save(codedFieldType);

        // Créer un type de rencontre
        consultationEncounterType = new EncounterType();
        consultationEncounterType.setName("Consultation");
        consultationEncounterType.setDescription("Consultation médicale standard");
        consultationEncounterType = encounterTypeRepository.save(consultationEncounterType);
    }

    @Test
    void testCreateFormWithFields() {
        // GIVEN - Créer un formulaire avec 3 champs
        Form form = new Form();
        form.setName("Formulaire de consultation");
        form.setVersion("1.0");
        form.setEncounterType(consultationEncounterType);
        form.setDescription("Premier formulaire de test");
        form.setCreator(1);

        // Créer des champs
        Field field1 = new Field();
        field1.setName("Température");
        field1.setFieldType(numericFieldType);
        field1.setCreator(1);
        field1 = fieldRepository.save(field1);

        Field field2 = new Field();
        field2.setName("Symptômes");
        field2.setFieldType(textFieldType);
        field2.setCreator(1);
        field2 = fieldRepository.save(field2);

        Field field3 = new Field();
        field3.setName("Diagnostic");
        field3.setFieldType(textFieldType);
        field3.setCreator(1);
        field3 = fieldRepository.save(field3);

        // Sauvegarder le formulaire
        Form savedForm = formService.save(form);

        // Ajouter les champs au formulaire
        FormField formField1 = new FormField();
        formField1.setForm(savedForm);
        formField1.setField(field1);
        formField1.setFieldNumber(1);
        formField1.setRequired(true);
        formField1.setCreator(1);
        formFieldRepository.save(formField1);

        FormField formField2 = new FormField();
        formField2.setForm(savedForm);
        formField2.setField(field2);
        formField2.setFieldNumber(2);
        formField2.setRequired(false);
        formField2.setCreator(1);
        formFieldRepository.save(formField2);

        FormField formField3 = new FormField();
        formField3.setForm(savedForm);
        formField3.setField(field3);
        formField3.setFieldNumber(3);
        formField3.setRequired(true);
        formField3.setCreator(1);
        formFieldRepository.save(formField3);

        // WHEN - Récupérer le formulaire avec ses champs
        Form retrievedForm = formService.findById(savedForm.getFormId()).orElse(null);
        List<FormField> formFields = formService.getFormFields(savedForm.getFormId());

        // THEN - Vérifier que tout est créé correctement
        assertNotNull(retrievedForm);
        assertEquals("Formulaire de consultation", retrievedForm.getName());
        assertEquals("1.0", retrievedForm.getVersion());
        assertFalse(retrievedForm.getPublished());
        assertFalse(retrievedForm.getRetired());
        assertNotNull(retrievedForm.getUuid());

        assertEquals(3, formFields.size());
        assertEquals("Température", formFields.get(0).getField().getName());
        assertTrue(formFields.get(0).getRequired());
        assertEquals("Symptômes", formFields.get(1).getField().getName());
        assertFalse(formFields.get(1).getRequired());
        assertEquals("Diagnostic", formFields.get(2).getField().getName());
        assertTrue(formFields.get(2).getRequired());
    }

    @Test
    void testPublishForm() {
        // GIVEN - Créer un formulaire en brouillon
        Form form = new Form();
        form.setName("Formulaire à publier");
        form.setVersion("1.0");
        form.setEncounterType(consultationEncounterType);
        form.setPublished(false);
        form.setCreator(1);
        Form savedForm = formService.save(form);

        // WHEN - Publier le formulaire
        Form publishedForm = formService.publishForm(savedForm.getFormId());

        // THEN - Vérifier que le formulaire est publié
        assertNotNull(publishedForm);
        assertTrue(publishedForm.getPublished());
        assertNotNull(publishedForm.getDateCreated());
    }

    @Test
    void testUnpublishForm() {
        // GIVEN - Créer un formulaire publié
        Form form = new Form();
        form.setName("Formulaire publié");
        form.setVersion("1.0");
        form.setEncounterType(consultationEncounterType);
        form.setPublished(true);
        form.setCreator(1);
        Form savedForm = formService.save(form);

        // WHEN - Dépublier le formulaire
        Form unpublishedForm = formService.unpublishForm(savedForm.getFormId());

        // THEN - Vérifier que le formulaire est dépublié
        assertNotNull(unpublishedForm);
        assertFalse(unpublishedForm.getPublished());
    }

    @Test
    void testRetireForm() {
        // GIVEN - Créer un formulaire publié
        Form form = new Form();
        form.setName("Formulaire à retirer");
        form.setVersion("1.0");
        form.setEncounterType(consultationEncounterType);
        form.setPublished(true);
        form.setRetired(false);
        form.setCreator(1);
        Form savedForm = formService.save(form);

        // WHEN - Retirer le formulaire
        String retireReason = "Formulaire obsolète - remplacé par v2.0";
        Form retiredForm = formService.retireForm(savedForm.getFormId(), retireReason);

        // THEN - Vérifier que le formulaire est retiré
        assertNotNull(retiredForm);
        assertTrue(retiredForm.getRetired());
        assertEquals(retireReason, retiredForm.getRetireReason());
        assertNotNull(retiredForm.getDateRetired());
        assertNotNull(retiredForm.getRetiredBy());
    }

    @Test
    void testFindPublishedForms() {
        // GIVEN - Créer plusieurs formulaires (certains publiés, d'autres non)
        Form form1 = new Form();
        form1.setName("Form 1 - Publié");
        form1.setVersion("1.0");
        form1.setEncounterType(consultationEncounterType);
        form1.setPublished(true);
        form1.setRetired(false);
        form1.setCreator(1);
        formService.save(form1);

        Form form2 = new Form();
        form2.setName("Form 2 - Non publié");
        form2.setVersion("1.0");
        form2.setEncounterType(consultationEncounterType);
        form2.setPublished(false);
        form2.setRetired(false);
        form2.setCreator(1);
        formService.save(form2);

        Form form3 = new Form();
        form3.setName("Form 3 - Publié");
        form3.setVersion("1.0");
        form3.setEncounterType(consultationEncounterType);
        form3.setPublished(true);
        form3.setRetired(false);
        form3.setCreator(1);
        formService.save(form3);

        Form form4 = new Form();
        form4.setName("Form 4 - Retiré");
        form4.setVersion("1.0");
        form4.setEncounterType(consultationEncounterType);
        form4.setPublished(true);
        form4.setRetired(true);
        form4.setCreator(1);
        formService.save(form4);

        // WHEN - Rechercher les formulaires publiés et non retirés
        List<Form> publishedForms = formRepository.findByPublishedTrueAndRetiredFalse();

        // THEN - Seulement les formulaires publiés et non retirés doivent être retournés
        assertEquals(2, publishedForms.size());
        assertTrue(publishedForms.stream().allMatch(Form::getPublished));
        assertTrue(publishedForms.stream().noneMatch(Form::getRetired));
    }

    @Test
    void testDuplicateForm() {
        // GIVEN - Créer un formulaire avec des champs
        Form originalForm = new Form();
        originalForm.setName("Consultation Pédiatrique");
        originalForm.setVersion("1.0");
        originalForm.setEncounterType(consultationEncounterType);
        originalForm.setDescription("Version originale");
        originalForm.setPublished(true);
        originalForm.setCreator(1);
        Form savedOriginal = formService.save(originalForm);

        // Ajouter des champs au formulaire original
        Field field1 = new Field();
        field1.setName("Poids");
        field1.setFieldType(numericFieldType);
        field1.setCreator(1);
        field1 = fieldRepository.save(field1);

        Field field2 = new Field();
        field2.setName("Taille");
        field2.setFieldType(numericFieldType);
        field2.setCreator(1);
        field2 = fieldRepository.save(field2);

        FormField formField1 = new FormField();
        formField1.setForm(savedOriginal);
        formField1.setField(field1);
        formField1.setFieldNumber(1);
        formField1.setRequired(true);
        formField1.setCreator(1);
        formFieldRepository.save(formField1);

        FormField formField2 = new FormField();
        formField2.setForm(savedOriginal);
        formField2.setField(field2);
        formField2.setFieldNumber(2);
        formField2.setRequired(true);
        formField2.setCreator(1);
        formFieldRepository.save(formField2);

        // WHEN - Dupliquer le formulaire
        Form duplicatedForm = formService.duplicateForm(savedOriginal, "2.0");

        // THEN - Vérifier que la duplication est correcte
        assertNotNull(duplicatedForm);
        assertNotEquals(savedOriginal.getFormId(), duplicatedForm.getFormId());
        assertEquals("Consultation Pédiatrique", duplicatedForm.getName());
        assertEquals("2.0", duplicatedForm.getVersion());
        assertFalse(duplicatedForm.getPublished()); // Nouvelle version commence en brouillon
        assertFalse(duplicatedForm.getRetired());
        assertNotEquals(savedOriginal.getUuid(), duplicatedForm.getUuid());

        // Vérifier que les champs ont été dupliqués
        List<FormField> duplicatedFields = formService.getFormFields(duplicatedForm.getFormId());
        assertEquals(2, duplicatedFields.size());
        assertEquals("Poids", duplicatedFields.get(0).getField().getName());
        assertEquals("Taille", duplicatedFields.get(1).getField().getName());

        // Vérifier que l'original n'est pas modifié
        Form unchangedOriginal = formService.findById(savedOriginal.getFormId()).orElse(null);
        assertNotNull(unchangedOriginal);
        assertTrue(unchangedOriginal.getPublished());
        assertEquals("1.0", unchangedOriginal.getVersion());
    }

    @Test
    void testFormVersioningWorkflow() {
        // GIVEN - Créer une première version d'un formulaire
        Form v1 = new Form();
        v1.setName("Formulaire de Vaccination");
        v1.setVersion("1.0");
        v1.setEncounterType(consultationEncounterType);
        v1.setDescription("Version initiale");
        v1.setCreator(1);
        Form savedV1 = formService.save(v1);

        // Publier la v1
        formService.publishForm(savedV1.getFormId());

        // WHEN - Créer une v2 en dupliquant v1
        Form v2 = formService.duplicateForm(savedV1, "2.0");
        
        // Modifier et publier v2
        v2.setDescription("Version améliorée avec nouveaux champs");
        formService.save(v2);
        formService.publishForm(v2.getFormId());

        // Retirer v1
        formService.retireForm(savedV1.getFormId(), "Remplacé par v2.0");

        // THEN - Vérifier l'état final
        Form finalV1 = formService.findById(savedV1.getFormId()).orElse(null);
        Form finalV2 = formService.findById(v2.getFormId()).orElse(null);

        // V1 doit être retiré
        assertNotNull(finalV1);
        assertTrue(finalV1.getRetired());
        assertEquals("Remplacé par v2.0", finalV1.getRetireReason());

        // V2 doit être publié et actif
        assertNotNull(finalV2);
        assertTrue(finalV2.getPublished());
        assertFalse(finalV2.getRetired());
        assertEquals("2.0", finalV2.getVersion());

        // Seul v2 doit apparaître dans les formulaires actifs
        List<Form> activeForms = formRepository.findByPublishedTrueAndRetiredFalse();
        assertEquals(1, activeForms.size());
        assertEquals("2.0", activeForms.get(0).getVersion());
    }
}
