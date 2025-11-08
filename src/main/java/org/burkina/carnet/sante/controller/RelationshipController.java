package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.RelationshipDTO;
import org.burkina.carnet.sante.entity.Person;
import org.burkina.carnet.sante.entity.Relationship;
import org.burkina.carnet.sante.entity.RelationshipType;
import org.burkina.carnet.sante.repository.PersonRepository;
import org.burkina.carnet.sante.service.RelationshipService;
import org.burkina.carnet.sante.service.RelationshipTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/relationships")
public class RelationshipController {
    
    @Autowired
    private RelationshipService service;
    
    @Autowired
    private PersonRepository personRepository;
    
    @Autowired
    private RelationshipTypeService typeService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllRelationships() {
        List<Relationship> relationships = service.findAll();
        Map<String, Object> response = new HashMap<>();
        response.put("count", relationships.size());
        response.put("results", relationships);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createRelationship(@RequestBody RelationshipDTO dto) {
        Person personA = personRepository.findById(dto.getPersonAId())
            .orElseThrow(() -> new RuntimeException("Personne A non trouvée"));
        Person personB = personRepository.findById(dto.getPersonBId())
            .orElseThrow(() -> new RuntimeException("Personne B non trouvée"));
        RelationshipType type = typeService.findById(dto.getRelationshipTypeId())
            .orElseThrow(() -> new RuntimeException("Type de relation non trouvé"));
        Relationship relationship = new Relationship();
        relationship.setPersonA(personA);
        relationship.setPersonB(personB);
        relationship.setRelationshipType(type);
        relationship.setStartDate(dto.getStartDate());
        relationship.setEndDate(dto.getEndDate());
        relationship.setCreator(1);
        relationship.setVoided(false);
        Relationship created = service.save(relationship);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Relation créée");
        response.put("relationship", created);
        return ResponseEntity.ok(response);
    }
}

