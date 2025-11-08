package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Form;
import org.burkina.carnet.sante.entity.FormField;
import org.burkina.carnet.sante.repository.FormFieldRepository;
import org.burkina.carnet.sante.repository.FormRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service pour la gestion des formulaires cliniques
 */
@Service
@Transactional
public class FormService {
    
    @Autowired
    private FormRepository formRepository;
    
    @Autowired
    private FormFieldRepository formFieldRepository;
    
    // CREATE
    public Form save(Form form) {
        if (form.getFormId() == null) {
            // Nouveau formulaire
            form.setDateCreated(LocalDateTime.now());
        } else {
            // Mise à jour
            form.setDateChanged(LocalDateTime.now());
        }
        return formRepository.save(form);
    }
    
    public Form createForm(String name, String version, String description, Integer encounterTypeId) {
        Form form = new Form(name, version, description);
        form.setCreator(1); // TODO: Get from security context
        return save(form);
    }
    
    // READ
    @Transactional(readOnly = true)
    public Optional<Form> findById(Integer formId) {
        return formRepository.findById(formId);
    }
    
    @Transactional(readOnly = true)
    public Optional<Form> findByIdWithFields(Integer formId) {
        return formRepository.findByIdWithFields(formId);
    }
    
    @Transactional(readOnly = true)
    public Optional<Form> findByUuid(String uuid) {
        return formRepository.findByUuid(uuid);
    }
    
    @Transactional(readOnly = true)
    public Optional<Form> findByNameAndVersion(String name, String version) {
        return formRepository.findByNameAndVersion(name, version);
    }
    
    @Transactional(readOnly = true)
    public List<Form> findAll() {
        return formRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Form> findAllActive() {
        return formRepository.findByRetiredFalse();
    }
    
    @Transactional(readOnly = true)
    public List<Form> findAllPublished() {
        return formRepository.findByPublishedTrueAndRetiredFalse();
    }
    
    @Transactional(readOnly = true)
    public List<Form> findByEncounterType(Integer encounterTypeId) {
        return formRepository.findByEncounterType(encounterTypeId);
    }
    
    @Transactional(readOnly = true)
    public List<Form> searchByName(String name) {
        return formRepository.searchByName(name);
    }
    
    // UPDATE - Publish
    public Form publishForm(Integer formId) {
        Optional<Form> optForm = formRepository.findById(formId);
        if (optForm.isEmpty()) {
            throw new IllegalArgumentException("Form not found: " + formId);
        }
        
        Form form = optForm.get();
        form.setPublished(true);
        form.setDateChanged(LocalDateTime.now());
        form.setChangedBy(1); // TODO: Get from security context
        return formRepository.save(form);
    }
    
    public Form unpublishForm(Integer formId) {
        Optional<Form> optForm = formRepository.findById(formId);
        if (optForm.isEmpty()) {
            throw new IllegalArgumentException("Form not found: " + formId);
        }
        
        Form form = optForm.get();
        form.setPublished(false);
        form.setDateChanged(LocalDateTime.now());
        form.setChangedBy(1);
        return formRepository.save(form);
    }
    
    // RETIRE (soft delete)
    public Form retireForm(Integer formId, String reason) {
        Optional<Form> optForm = formRepository.findById(formId);
        if (optForm.isEmpty()) {
            throw new IllegalArgumentException("Form not found: " + formId);
        }
        
        Form form = optForm.get();
        form.setRetired(true);
        form.setRetireReason(reason);
        form.setDateRetired(LocalDateTime.now());
        form.setRetiredBy(1); // TODO: Get from security context
        return formRepository.save(form);
    }
    
    public Form unretireForm(Integer formId) {
        Optional<Form> optForm = formRepository.findById(formId);
        if (optForm.isEmpty()) {
            throw new IllegalArgumentException("Form not found: " + formId);
        }
        
        Form form = optForm.get();
        form.setRetired(false);
        form.setRetireReason(null);
        form.setDateRetired(null);
        form.setRetiredBy(null);
        return formRepository.save(form);
    }
    
    // DELETE (hard delete)
    public void delete(Integer formId) {
        formRepository.deleteById(formId);
    }
    
    // FormField management
    public FormField addFieldToForm(Form form, FormField formField) {
        formField.setForm(form);
        formField.setCreator(1); // TODO: Get from security context
        return formFieldRepository.save(formField);
    }
    
    @Transactional(readOnly = true)
    public List<FormField> getFormFields(Integer formId) {
        return formFieldRepository.findByFormOrderByFieldNumber(formId);
    }
    
    @Transactional(readOnly = true)
    public List<FormField> getRequiredFields(Integer formId) {
        return formFieldRepository.findRequiredFieldsByForm(formId);
    }
    
    // Versioning
    public Form duplicateForm(Form originalForm, String newVersion) {
        Form newForm = new Form();
        newForm.setName(originalForm.getName());
        newForm.setVersion(newVersion);
        newForm.setDescription(originalForm.getDescription());
        newForm.setEncounterType(originalForm.getEncounterType());
        newForm.setPublished(false); // Nouvelle version non publiée par défaut
        newForm.setCreator(1); // TODO: Get from security context
        
        Form savedForm = formRepository.save(newForm);
        
        // Copier les FormFields
        List<FormField> originalFields = formFieldRepository.findByFormOrderByFieldNumber(originalForm.getFormId());
        for (FormField originalField : originalFields) {
            FormField newField = new FormField();
            newField.setForm(savedForm);
            newField.setField(originalField.getField());
            newField.setFieldNumber(originalField.getFieldNumber());
            newField.setFieldPart(originalField.getFieldPart());
            newField.setPageNumber(originalField.getPageNumber());
            newField.setMinOccurs(originalField.getMinOccurs());
            newField.setMaxOccurs(originalField.getMaxOccurs());
            newField.setRequired(originalField.getRequired());
            newField.setSortWeight(originalField.getSortWeight());
            newField.setCreator(1);
            formFieldRepository.save(newField);
        }
        
        return savedForm;
    }
}
