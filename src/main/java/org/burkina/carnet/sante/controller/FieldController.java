package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.FieldAnswerDTO;
import org.burkina.carnet.sante.dto.FieldDTO;
import org.burkina.carnet.sante.entity.Field;
import org.burkina.carnet.sante.entity.FieldAnswer;
import org.burkina.carnet.sante.entity.FieldType;
import org.burkina.carnet.sante.service.FieldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Contrôleur REST pour la gestion des champs réutilisables
 */
@RestController
@RequestMapping("/api/fields")
public class FieldController {
    
    @Autowired
    private FieldService fieldService;
    
    /**
     * Liste tous les champs réutilisables (non retirés par défaut)
     * GET /api/fields?includeRetired=false
     */
    @GetMapping
    public ResponseEntity<List<FieldDTO>> getAllFields(
            @RequestParam(required = false, defaultValue = "false") boolean includeRetired) {
        
        List<Field> fields;
        if (includeRetired) {
            fields = fieldService.findAll();
        } else {
            fields = fieldService.findAllActive();
        }
        
        List<FieldDTO> fieldDTOs = fields.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(fieldDTOs);
    }
    
    /**
     * Récupère un champ par ID avec ses réponses (pour CODED)
     * GET /api/fields/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<FieldDTO> getFieldById(@PathVariable Integer id) {
        Optional<Field> fieldOpt = fieldService.findByIdWithAnswers(id);
        
        if (fieldOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        FieldDTO fieldDTO = convertToDetailedDTO(fieldOpt.get());
        return ResponseEntity.ok(fieldDTO);
    }
    
    /**
     * Recherche des champs par nom
     * GET /api/fields/search?name=temperature
     */
    @GetMapping("/search")
    public ResponseEntity<List<FieldDTO>> searchFields(@RequestParam String name) {
        List<Field> fields = fieldService.searchByName(name);
        
        List<FieldDTO> fieldDTOs = fields.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(fieldDTOs);
    }
    
    /**
     * Récupère les champs par type
     * GET /api/fields/type/{fieldTypeId}
     */
    @GetMapping("/type/{fieldTypeId}")
    public ResponseEntity<List<FieldDTO>> getFieldsByType(@PathVariable Integer fieldTypeId) {
        List<Field> fields = fieldService.findByFieldType(fieldTypeId);
        
        List<FieldDTO> fieldDTOs = fields.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(fieldDTOs);
    }
    
    /**
     * Récupère les champs par concept
     * GET /api/fields/concept/{conceptId}
     */
    @GetMapping("/concept/{conceptId}")
    public ResponseEntity<List<FieldDTO>> getFieldsByConcept(@PathVariable Integer conceptId) {
        List<Field> fields = fieldService.findByConcept(conceptId);
        
        List<FieldDTO> fieldDTOs = fields.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(fieldDTOs);
    }
    
    /**
     * Crée un nouveau champ réutilisable
     * POST /api/fields
     */
    @PostMapping
    public ResponseEntity<FieldDTO> createField(@RequestBody FieldDTO fieldDTO) {
        Field field = convertToEntity(fieldDTO);
        
        Field savedField = fieldService.save(field);
        FieldDTO responseDTO = convertToDTO(savedField);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    
    /**
     * Met à jour un champ existant
     * PUT /api/fields/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<FieldDTO> updateField(@PathVariable Integer id, @RequestBody FieldDTO fieldDTO) {
        Optional<Field> existingFieldOpt = fieldService.findById(id);
        
        if (existingFieldOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Field existingField = existingFieldOpt.get();
        updateFieldFromDTO(existingField, fieldDTO);
        
        Field updatedField = fieldService.save(existingField);
        FieldDTO responseDTO = convertToDTO(updatedField);
        
        return ResponseEntity.ok(responseDTO);
    }
    
    /**
     * Retire un champ avec raison
     * DELETE /api/fields/{id}/retire?reason=Obsolete
     */
    @DeleteMapping("/{id}/retire")
    public ResponseEntity<FieldDTO> retireField(@PathVariable Integer id, @RequestParam String reason) {
        try {
            Field field = fieldService.retireField(id, reason);
            FieldDTO fieldDTO = convertToDTO(field);
            return ResponseEntity.ok(fieldDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Liste tous les types de champs
     * GET /api/fields/types
     */
    @GetMapping("/types")
    public ResponseEntity<List<Map<String, Object>>> getFieldTypes(
            @RequestParam(required = false, defaultValue = "false") boolean onlySimple) {
        
        List<FieldType> fieldTypes;
        if (onlySimple) {
            fieldTypes = fieldService.getSimpleFieldTypes();
        } else {
            fieldTypes = fieldService.getAllFieldTypes();
        }
        
        List<Map<String, Object>> typeDTOs = fieldTypes.stream()
                .map(this::convertFieldTypeToMap)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(typeDTOs);
    }
    
    // ==================== Méthodes de conversion ====================
    
    /**
     * Convertit Field vers FieldDTO (version simple sans réponses)
     */
    private FieldDTO convertToDTO(Field field) {
        FieldDTO dto = new FieldDTO();
        dto.setFieldId(field.getFieldId());
        dto.setName(field.getName());
        dto.setDescription(field.getDescription());
        dto.setDefaultValue(field.getDefaultValue());
        dto.setSelectMultiple(field.getSelectMultiple());
        dto.setTableName(field.getTableName());
        dto.setAttributeName(field.getAttributeName());
        dto.setRetired(field.getRetired());
        dto.setRetireReason(field.getRetireReason());
        dto.setUuid(field.getUuid());
        
        // Type de champ dénormalisé
        if (field.getFieldType() != null) {
            dto.setFieldTypeId(field.getFieldType().getFieldTypeId());
            dto.setFieldTypeName(field.getFieldType().getName());
            dto.setIsSet(field.getFieldType().getIsSet());
        }
        
        // Concept dénormalisé
        if (field.getConcept() != null) {
            dto.setConceptId(field.getConcept().getConceptId());
            // TODO: Récupérer le nom du concept
            dto.setConceptName(field.getConcept().getConceptId().toString());
        }
        
        return dto;
    }
    
    /**
     * Convertit Field vers FieldDTO avec toutes les réponses
     */
    private FieldDTO convertToDetailedDTO(Field field) {
        FieldDTO dto = convertToDTO(field);
        
        // Ajouter les réponses pour les champs CODED
        if (field.getAnswers() != null && !field.getAnswers().isEmpty()) {
            List<FieldAnswerDTO> answerDTOs = field.getAnswers().stream()
                    .map(this::convertAnswerToDTO)
                    .collect(Collectors.toList());
            dto.setAnswers(answerDTOs);
        }
        
        return dto;
    }
    
    /**
     * Convertit FieldAnswer vers FieldAnswerDTO
     */
    private FieldAnswerDTO convertAnswerToDTO(FieldAnswer answer) {
        FieldAnswerDTO dto = new FieldAnswerDTO();
        dto.setFieldAnswerId(answer.getFieldAnswerId());
        dto.setFieldId(answer.getField().getFieldId());
        dto.setUuid(answer.getUuid());
        
        // Concept answer dénormalisé
        if (answer.getAnswer() != null) {
            dto.setAnswerId(answer.getAnswer().getConceptId());
            dto.setAnswerUuid(answer.getAnswer().getUuid());
            // TODO: Récupérer le nom du concept
            dto.setAnswerName(answer.getAnswer().getConceptId().toString());
        }
        
        return dto;
    }
    
    /**
     * Convertit FieldDTO vers Field (pour création)
     */
    private Field convertToEntity(FieldDTO dto) {
        Field field = new Field();
        field.setName(dto.getName());
        field.setDescription(dto.getDescription());
        field.setDefaultValue(dto.getDefaultValue());
        field.setSelectMultiple(dto.getSelectMultiple() != null ? dto.getSelectMultiple() : false);
        field.setTableName(dto.getTableName());
        field.setAttributeName(dto.getAttributeName());
        field.setCreator(1); // TODO: Récupérer l'utilisateur authentifié
        
        // TODO: Charger FieldType si fieldTypeId fourni
        // TODO: Charger Concept si conceptId fourni
        
        return field;
    }
    
    /**
     * Met à jour un Field existant depuis FieldDTO
     */
    private void updateFieldFromDTO(Field field, FieldDTO dto) {
        if (dto.getName() != null) {
            field.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            field.setDescription(dto.getDescription());
        }
        if (dto.getDefaultValue() != null) {
            field.setDefaultValue(dto.getDefaultValue());
        }
        if (dto.getSelectMultiple() != null) {
            field.setSelectMultiple(dto.getSelectMultiple());
        }
        if (dto.getTableName() != null) {
            field.setTableName(dto.getTableName());
        }
        if (dto.getAttributeName() != null) {
            field.setAttributeName(dto.getAttributeName());
        }
        
        field.setChangedBy(1); // TODO: Récupérer l'utilisateur authentifié
        
        // TODO: Mettre à jour FieldType si fieldTypeId fourni
        // TODO: Mettre à jour Concept si conceptId fourni
    }
    
    /**
     * Convertit FieldType vers Map simple
     */
    private Map<String, Object> convertFieldTypeToMap(FieldType fieldType) {
        Map<String, Object> map = new HashMap<>();
        map.put("fieldTypeId", fieldType.getFieldTypeId());
        map.put("name", fieldType.getName());
        map.put("description", fieldType.getDescription());
        map.put("isSet", fieldType.getIsSet());
        map.put("uuid", fieldType.getUuid());
        return map;
    }
}
