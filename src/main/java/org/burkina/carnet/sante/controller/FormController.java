package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.FieldAnswerDTO;
import org.burkina.carnet.sante.dto.FormDTO;
import org.burkina.carnet.sante.dto.FormFieldDTO;
import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.service.FormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Contrôleur REST pour la gestion des formulaires
 */
@RestController
@RequestMapping("/api/forms")
public class FormController {
    
    @Autowired
    private FormService formService;
    
    /**
     * Liste tous les formulaires publiés (non retirés par défaut)
     * GET /api/forms?includeRetired=false
     */
    @GetMapping
    public ResponseEntity<List<FormDTO>> getAllForms(
            @RequestParam(required = false, defaultValue = "false") boolean includeRetired) {
        
        List<Form> forms;
        if (includeRetired) {
            forms = formService.findAll();
        } else {
            forms = formService.findAllPublished();
        }
        
        List<FormDTO> formDTOs = forms.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(formDTOs);
    }
    
    /**
     * Récupère un formulaire par ID avec tous ses champs
     * GET /api/forms/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<FormDTO> getFormById(@PathVariable Integer id) {
        Optional<Form> formOpt = formService.findByIdWithFields(id);
        
        if (formOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        FormDTO formDTO = convertToDetailedDTO(formOpt.get());
        return ResponseEntity.ok(formDTO);
    }
    
    /**
     * Recherche des formulaires par nom
     * GET /api/forms/search?name=consultation
     */
    @GetMapping("/search")
    public ResponseEntity<List<FormDTO>> searchForms(@RequestParam String name) {
        List<Form> forms = formService.searchByName(name);
        
        List<FormDTO> formDTOs = forms.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(formDTOs);
    }
    
    /**
     * Récupère les formulaires par type de rencontre
     * GET /api/forms/encounter-type/{encounterTypeId}
     */
    @GetMapping("/encounter-type/{encounterTypeId}")
    public ResponseEntity<List<FormDTO>> getFormsByEncounterType(@PathVariable Integer encounterTypeId) {
        List<Form> forms = formService.findByEncounterType(encounterTypeId);
        
        List<FormDTO> formDTOs = forms.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(formDTOs);
    }
    
    /**
     * Crée un nouveau formulaire (en mode brouillon)
     * POST /api/forms
     */
    @PostMapping
    public ResponseEntity<FormDTO> createForm(@RequestBody FormDTO formDTO) {
        Form form = convertToEntity(formDTO);
        form.setPublished(false); // Nouveau formulaire = brouillon
        
        Form savedForm = formService.save(form);
        FormDTO responseDTO = convertToDTO(savedForm);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    
    /**
     * Met à jour un formulaire existant
     * PUT /api/forms/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<FormDTO> updateForm(@PathVariable Integer id, @RequestBody FormDTO formDTO) {
        Optional<Form> existingFormOpt = formService.findById(id);
        
        if (existingFormOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Form existingForm = existingFormOpt.get();
        updateFormFromDTO(existingForm, formDTO);
        
        Form updatedForm = formService.save(existingForm);
        FormDTO responseDTO = convertToDTO(updatedForm);
        
        return ResponseEntity.ok(responseDTO);
    }
    
    /**
     * Publie un formulaire (le rend utilisable)
     * POST /api/forms/{id}/publish
     */
    @PostMapping("/{id}/publish")
    public ResponseEntity<FormDTO> publishForm(@PathVariable Integer id) {
        try {
            Form form = formService.publishForm(id);
            FormDTO formDTO = convertToDTO(form);
            return ResponseEntity.ok(formDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Dépublie un formulaire
     * POST /api/forms/{id}/unpublish
     */
    @PostMapping("/{id}/unpublish")
    public ResponseEntity<FormDTO> unpublishForm(@PathVariable Integer id) {
        try {
            Form form = formService.unpublishForm(id);
            FormDTO formDTO = convertToDTO(form);
            return ResponseEntity.ok(formDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Retire un formulaire avec raison
     * DELETE /api/forms/{id}/retire?reason=Obsolete
     */
    @DeleteMapping("/{id}/retire")
    public ResponseEntity<FormDTO> retireForm(@PathVariable Integer id, @RequestParam String reason) {
        try {
            Form form = formService.retireForm(id, reason);
            FormDTO formDTO = convertToDTO(form);
            return ResponseEntity.ok(formDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Duplique un formulaire avec une nouvelle version
     * POST /api/forms/{id}/duplicate?version=2.0
     */
    @PostMapping("/{id}/duplicate")
    public ResponseEntity<FormDTO> duplicateForm(@PathVariable Integer id, @RequestParam String version) {
        Optional<Form> originalFormOpt = formService.findById(id);
        
        if (originalFormOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Form duplicatedForm = formService.duplicateForm(originalFormOpt.get(), version);
        FormDTO formDTO = convertToDetailedDTO(duplicatedForm);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(formDTO);
    }
    
    /**
     * Récupère le schéma JSON du formulaire pour le frontend
     * GET /api/forms/{id}/schema
     */
    @GetMapping("/{id}/schema")
    public ResponseEntity<Map<String, Object>> getFormSchema(@PathVariable Integer id) {
        Optional<Form> formOpt = formService.findByIdWithFields(id);
        
        if (formOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Map<String, Object> schema = buildFormSchema(formOpt.get());
        return ResponseEntity.ok(schema);
    }
    
    // ==================== Méthodes de conversion ====================
    
    /**
     * Convertit Form vers FormDTO (version simple sans champs)
     */
    private FormDTO convertToDTO(Form form) {
        FormDTO dto = new FormDTO();
        dto.setFormId(form.getFormId());
        dto.setName(form.getName());
        dto.setVersion(form.getVersion());
        dto.setBuild(form.getBuild());
        dto.setPublished(form.getPublished());
        dto.setDescription(form.getDescription());
        dto.setRetired(form.getRetired());
        dto.setRetireReason(form.getRetireReason());
        dto.setUuid(form.getUuid());
        dto.setCreator(form.getCreator());
        dto.setDateCreated(form.getDateCreated());
        dto.setChangedBy(form.getChangedBy());
        dto.setDateChanged(form.getDateChanged());
        dto.setDateRetired(form.getDateRetired());
        dto.setRetiredBy(form.getRetiredBy());
        
        // Relations dénormalisées
        if (form.getEncounterType() != null) {
            dto.setEncounterTypeId(form.getEncounterType().getEncounterTypeId());
            dto.setEncounterTypeName(form.getEncounterType().getName());
        }
        
        return dto;
    }
    
    /**
     * Convertit Form vers FormDTO avec tous les champs détaillés
     */
    private FormDTO convertToDetailedDTO(Form form) {
        FormDTO dto = convertToDTO(form);
        
        // Ajouter les champs du formulaire triés par fieldNumber
        List<FormFieldDTO> formFieldDTOs = form.getOrderedFormFields().stream()
                .map(this::convertFormFieldToDTO)
                .collect(Collectors.toList());
        
        dto.setFormFields(formFieldDTOs);
        
        return dto;
    }
    
    /**
     * Convertit FormField vers FormFieldDTO
     */
    private FormFieldDTO convertFormFieldToDTO(FormField formField) {
        FormFieldDTO dto = new FormFieldDTO();
        dto.setFormFieldId(formField.getFormFieldId());
        dto.setFormId(formField.getForm().getFormId());
        dto.setFieldId(formField.getField().getFieldId());
        dto.setFieldNumber(formField.getFieldNumber());
        dto.setFieldPart(formField.getFieldPart());
        dto.setPageNumber(formField.getPageNumber());
        dto.setMinOccurs(formField.getMinOccurs());
        dto.setMaxOccurs(formField.getMaxOccurs());
        dto.setRequired(formField.getRequired());
        dto.setSortWeight(formField.getSortWeight());
        
        // Informations dénormalisées du Field
        Field field = formField.getField();
        dto.setFieldName(field.getName());
        dto.setFieldDescription(field.getDescription());
        dto.setSelectMultiple(field.getSelectMultiple());
        
        // Type de champ
        if (field.getFieldType() != null) {
            dto.setFieldTypeName(field.getFieldType().getName());
        }
        
        // Concept
        if (field.getConcept() != null) {
            dto.setConceptId(field.getConcept().getConceptId());
            dto.setConceptName(field.getConcept().getConceptId().toString()); // TODO: récupérer le nom réel
        }
        
        // Parent (pour les groupes)
        if (formField.getParent() != null) {
            dto.setParentId(formField.getParent().getFormFieldId());
            dto.setParentName(formField.getParent().getField().getName());
        }
        
        return dto;
    }
    
    /**
     * Convertit FormDTO vers Form (pour création)
     */
    private Form convertToEntity(FormDTO dto) {
        Form form = new Form();
        form.setName(dto.getName());
        form.setVersion(dto.getVersion());
        form.setBuild(dto.getBuild());
        form.setDescription(dto.getDescription());
        form.setPublished(dto.getPublished() != null ? dto.getPublished() : false);
        form.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        // TODO: Charger EncounterType si encounterTypeId fourni
        
        return form;
    }
    
    /**
     * Met à jour une Form existante depuis FormDTO
     */
    private void updateFormFromDTO(Form form, FormDTO dto) {
        if (dto.getName() != null) {
            form.setName(dto.getName());
        }
        if (dto.getVersion() != null) {
            form.setVersion(dto.getVersion());
        }
        if (dto.getBuild() != null) {
            form.setBuild(dto.getBuild());
        }
        if (dto.getDescription() != null) {
            form.setDescription(dto.getDescription());
        }
        
        form.setChangedBy(1); // TODO: Récupérer l'utilisateur authentifié
        
        // TODO: Mettre à jour EncounterType si encounterTypeId fourni
    }
    
    /**
     * Construit un schéma JSON pour le rendu frontend
     */
    private Map<String, Object> buildFormSchema(Form form) {
        Map<String, Object> schema = new HashMap<>();
        schema.put("formId", form.getFormId());
        schema.put("name", form.getName());
        schema.put("version", form.getVersion());
        schema.put("description", form.getDescription());
        
        List<Map<String, Object>> fields = new ArrayList<>();
        for (FormField formField : form.getOrderedFormFields()) {
            Map<String, Object> fieldSchema = new HashMap<>();
            fieldSchema.put("fieldNumber", formField.getFieldNumber());
            fieldSchema.put("name", formField.getField().getName());
            fieldSchema.put("type", formField.getField().getFieldType().getName());
            fieldSchema.put("required", formField.getRequired());
            fieldSchema.put("defaultValue", formField.getField().getDefaultValue());
            
            // Ajouter les réponses pour les champs CODED
            if ("CODED".equals(formField.getField().getFieldType().getName())) {
                List<Map<String, Object>> answers = new ArrayList<>();
                for (FieldAnswer answer : formField.getField().getAnswers()) {
                    Map<String, Object> answerMap = new HashMap<>();
                    answerMap.put("id", answer.getAnswer().getConceptId());
                    // TODO: Récupérer le nom du concept
                    answers.add(answerMap);
                }
                fieldSchema.put("answers", answers);
            }
            
            fields.add(fieldSchema);
        }
        
        schema.put("fields", fields);
        return schema;
    }
}
