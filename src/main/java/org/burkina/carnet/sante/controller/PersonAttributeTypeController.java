package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.PersonAttributeTypeDTO;
import org.burkina.carnet.sante.entity.PersonAttributeType;
import org.burkina.carnet.sante.service.PersonAttributeTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/person-attribute-types")
public class PersonAttributeTypeController {
    
    @Autowired
    private PersonAttributeTypeService service;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllAttributeTypes() {
        List<PersonAttributeType> types = service.findAll();
        
        Map<String, Object> response = new HashMap<>();
        response.put("count", types.size());
        response.put("results", types);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/active")
    public ResponseEntity<Map<String, Object>> getActiveAttributeTypes() {
        List<PersonAttributeType> types = service.findAllActive();
        
        Map<String, Object> response = new HashMap<>();
        response.put("count", types.size());
        response.put("results", types);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PersonAttributeType> getAttributeTypeById(@PathVariable Integer id) {
        return service.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<PersonAttributeType> getAttributeTypeByUuid(@PathVariable String uuid) {
        return service.findByUuid(uuid)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<PersonAttributeType> getAttributeTypeByName(@PathVariable String name) {
        return service.findByName(name)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createAttributeType(@Valid @RequestBody PersonAttributeTypeDTO dto) {
        PersonAttributeType type = new PersonAttributeType();
        type.setName(dto.getName());
        type.setDescription(dto.getDescription());
        type.setFormat(dto.getFormat());
        type.setForeignKey(dto.getForeignKey());
        type.setSearchable(dto.getSearchable());
        type.setEditPrivilege(dto.getEditPrivilege());
        type.setViewPrivilege(dto.getViewPrivilege());
        type.setCreator(1); // TODO: Récupérer depuis session
        type.setRetired(false);
        
        PersonAttributeType created = service.save(type);
        
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Type d'attribut créé avec succès");
        response.put("personAttributeType", created);
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateAttributeType(
            @PathVariable Integer id,
            @Valid @RequestBody PersonAttributeTypeDTO dto) {
        return service.findById(id)
            .map(existing -> {
                existing.setName(dto.getName());
                existing.setDescription(dto.getDescription());
                existing.setFormat(dto.getFormat());
                existing.setForeignKey(dto.getForeignKey());
                existing.setSearchable(dto.getSearchable());
                existing.setEditPrivilege(dto.getEditPrivilege());
                existing.setViewPrivilege(dto.getViewPrivilege());
                
                PersonAttributeType updated = service.update(existing);
                
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Type d'attribut mis à jour avec succès");
                response.put("personAttributeType", updated);
                
                return ResponseEntity.ok(response);
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/{id}/retire")
    public ResponseEntity<Map<String, Object>> retireAttributeType(
            @PathVariable Integer id,
            @RequestParam String reason) {
        PersonAttributeType retired = service.retire(id, reason);
        
        if (retired != null) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Type d'attribut retiré avec succès");
            response.put("personAttributeType", retired);
            return ResponseEntity.ok(response);
        }
        
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteAttributeType(@PathVariable Integer id) {
        if (service.findById(id).isPresent()) {
            service.delete(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Type d'attribut supprimé avec succès");
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }
}

