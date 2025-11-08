package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.RelationshipTypeDTO;
import org.burkina.carnet.sante.entity.RelationshipType;
import org.burkina.carnet.sante.service.RelationshipTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/relationship-types")
public class RelationshipTypeController {
    
    @Autowired
    private RelationshipTypeService service;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllTypes() {
        List<RelationshipType> types = service.findAll();
        Map<String, Object> response = new HashMap<>();
        response.put("count", types.size());
        response.put("results", types);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<RelationshipType> getTypeById(@PathVariable Integer id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createType(@RequestBody RelationshipTypeDTO dto) {
        RelationshipType type = new RelationshipType();
        type.setAIsToB(dto.getAIsToB());
        type.setBIsToA(dto.getBIsToA());
        type.setDescription(dto.getDescription());
        type.setWeight(dto.getWeight());
        type.setPreferred(dto.getPreferred());
        type.setCreator(1);
        type.setRetired(false);
        RelationshipType created = service.save(type);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Type de relation créé");
        response.put("relationshipType", created);
        return ResponseEntity.ok(response);
    }
}

