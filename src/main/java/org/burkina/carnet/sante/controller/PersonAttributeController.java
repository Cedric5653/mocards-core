package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.PersonAttributeDTO;
import org.burkina.carnet.sante.entity.Person;
import org.burkina.carnet.sante.entity.PersonAttribute;
import org.burkina.carnet.sante.entity.PersonAttributeType;
import org.burkina.carnet.sante.repository.PersonRepository;
import org.burkina.carnet.sante.service.PersonAttributeService;
import org.burkina.carnet.sante.service.PersonAttributeTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/person-attributes")
public class PersonAttributeController {
    
    @Autowired
    private PersonAttributeService service;
    
    @Autowired
    private PersonAttributeTypeService typeService;
    
    @Autowired
    private PersonRepository personRepository;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllAttributes() {
        List<PersonAttribute> attributes = service.findAll();
        
        Map<String, Object> response = new HashMap<>();
        response.put("count", attributes.size());
        response.put("results", attributes);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/person/{personId}")
    public ResponseEntity<Map<String, Object>> getAttributesByPerson(@PathVariable Integer personId) {
        List<PersonAttribute> attributes = service.findByPersonId(personId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("count", attributes.size());
        response.put("results", attributes);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/person/{personId}/active")
    public ResponseEntity<Map<String, Object>> getActiveAttributesByPerson(@PathVariable Integer personId) {
        List<PersonAttribute> attributes = service.findActiveByPersonId(personId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("count", attributes.size());
        response.put("results", attributes);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PersonAttribute> getAttributeById(@PathVariable Integer id) {
        return service.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<PersonAttribute> getAttributeByUuid(@PathVariable String uuid) {
        return service.findByUuid(uuid)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createAttribute(@RequestBody PersonAttributeDTO dto) {
        // Charger la personne
        Person person = personRepository.findById(dto.getPersonId())
            .orElseThrow(() -> new RuntimeException("Personne non trouvée"));
        
        // Charger le type d'attribut
        PersonAttributeType type = typeService.findById(dto.getAttributeTypeId())
            .orElseThrow(() -> new RuntimeException("Type d'attribut non trouvé"));
        
        // Créer l'attribut
        PersonAttribute attribute = new PersonAttribute();
        attribute.setPerson(person);
        attribute.setAttributeType(type);
        attribute.setValue(dto.getValue());
        attribute.setPreferred(dto.getPreferred());
        attribute.setCreator(1); // TODO: Récupérer depuis session
        attribute.setVoided(false);
        
        PersonAttribute created = service.save(attribute);
        
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Attribut créé avec succès");
        response.put("personAttribute", created);
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateAttribute(
            @PathVariable Integer id,
            @RequestBody PersonAttributeDTO dto) {
        return service.findById(id)
            .map(existing -> {
                existing.setValue(dto.getValue());
                existing.setPreferred(dto.getPreferred());
                
                PersonAttribute updated = service.update(existing);
                
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Attribut mis à jour avec succès");
                response.put("personAttribute", updated);
                
                return ResponseEntity.ok(response);
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/{id}/void")
    public ResponseEntity<Map<String, Object>> voidAttribute(
            @PathVariable Integer id,
            @RequestParam String reason) {
        PersonAttribute voided = service.voidAttribute(id, reason);
        
        if (voided != null) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Attribut annulé avec succès");
            response.put("personAttribute", voided);
            return ResponseEntity.ok(response);
        }
        
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteAttribute(@PathVariable Integer id) {
        if (service.findById(id).isPresent()) {
            service.delete(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Attribut supprimé avec succès");
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }
}

