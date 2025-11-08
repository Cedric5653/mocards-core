package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Field;
import org.burkina.carnet.sante.entity.FieldAnswer;
import org.burkina.carnet.sante.entity.FieldType;
import org.burkina.carnet.sante.repository.FieldAnswerRepository;
import org.burkina.carnet.sante.repository.FieldRepository;
import org.burkina.carnet.sante.repository.FieldTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service pour la gestion des champs réutilisables
 */
@Service
@Transactional
public class FieldService {
    
    @Autowired
    private FieldRepository fieldRepository;
    
    @Autowired
    private FieldAnswerRepository fieldAnswerRepository;
    
    @Autowired
    private FieldTypeRepository fieldTypeRepository;
    
    // CREATE
    public Field save(Field field) {
        if (field.getFieldId() == null) {
            // Nouveau champ
            if (field.getUuid() == null) {
                field.setUuid(UUID.randomUUID().toString());
            }
            if (field.getDateCreated() == null) {
                field.setDateCreated(LocalDateTime.now());
            }
        } else {
            // Modification
            field.setDateChanged(LocalDateTime.now());
        }
        return fieldRepository.save(field);
    }
    
    // READ
    @Transactional(readOnly = true)
    public Optional<Field> findById(Integer id) {
        return fieldRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<Field> findByIdWithAnswers(Integer id) {
        return fieldRepository.findByIdWithAnswers(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<Field> findByUuid(String uuid) {
        return fieldRepository.findByUuid(uuid);
    }
    
    @Transactional(readOnly = true)
    public List<Field> findByName(String name) {
        return fieldRepository.findByName(name);
    }
    
    @Transactional(readOnly = true)
    public List<Field> findAll() {
        return fieldRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Field> findAllActive() {
        return fieldRepository.findByRetiredFalse();
    }
    
    @Transactional(readOnly = true)
    public List<Field> findByFieldType(Integer fieldTypeId) {
        return fieldRepository.findByFieldType(fieldTypeId);
    }
    
    @Transactional(readOnly = true)
    public List<Field> findByConcept(Integer conceptId) {
        return fieldRepository.findByConcept(conceptId);
    }
    
    @Transactional(readOnly = true)
    public List<Field> searchByName(String name) {
        return fieldRepository.searchByName(name);
    }
    
    // DELETE (retire)
    public Field retireField(Integer fieldId, String reason) {
        Optional<Field> optField = fieldRepository.findById(fieldId);
        if (optField.isEmpty()) {
            throw new IllegalArgumentException("Field not found: " + fieldId);
        }
        
        Field field = optField.get();
        field.setRetired(true);
        field.setRetireReason(reason);
        field.setDateRetired(LocalDateTime.now());
        field.setRetiredBy(1); // TODO: Get from security context
        return fieldRepository.save(field);
    }
    
    public Field unretireField(Integer fieldId) {
        Optional<Field> optField = fieldRepository.findById(fieldId);
        if (optField.isEmpty()) {
            throw new IllegalArgumentException("Field not found: " + fieldId);
        }
        
        Field field = optField.get();
        field.setRetired(false);
        field.setRetireReason(null);
        field.setDateRetired(null);
        field.setRetiredBy(null);
        return fieldRepository.save(field);
    }
    
    // FieldAnswer management
    public FieldAnswer addAnswerToField(Field field, Integer conceptId) {
        FieldAnswer answer = new FieldAnswer();
        answer.setField(field);
        // TODO: Charger le Concept
        answer.setUuid(UUID.randomUUID().toString());
        return fieldAnswerRepository.save(answer);
    }
    
    @Transactional(readOnly = true)
    public List<FieldAnswer> getFieldAnswers(Integer fieldId) {
        return fieldAnswerRepository.findByField(fieldId);
    }
    
    // FieldType management
    @Transactional(readOnly = true)
    public List<FieldType> getAllFieldTypes() {
        return fieldTypeRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<FieldType> getFieldTypeByName(String name) {
        return fieldTypeRepository.findByName(name);
    }
    
    @Transactional(readOnly = true)
    public List<FieldType> getSimpleFieldTypes() {
        return fieldTypeRepository.findByIsSetFalse();
    }
    
    @Transactional(readOnly = true)
    public List<FieldType> getSetFieldTypes() {
        return fieldTypeRepository.findByIsSetTrue();
    }
}
