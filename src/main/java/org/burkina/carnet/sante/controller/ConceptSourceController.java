package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.ConceptSourceDTO;
import org.burkina.carnet.sante.entity.ConceptSource;
import org.burkina.carnet.sante.service.ConceptSourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/concept-sources")
public class ConceptSourceController {
    @Autowired
    private ConceptSourceService service;
    
    @PostMapping
    public ResponseEntity<ConceptSourceDTO> create(@RequestBody ConceptSourceDTO dto) {
        ConceptSource source = new ConceptSource();
        source.setName(dto.getName());
        source.setDescription(dto.getDescription());
        source.setHl7Code(dto.getHl7Code());
        source.setUniqueId(dto.getUniqueId());
        source.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        ConceptSource saved = service.save(source);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<ConceptSourceDTO>> findAll() {
        List<ConceptSourceDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ConceptSourceDTO> findById(@PathVariable Integer id) {
        Optional<ConceptSource> source = service.findById(id);
        return source.map(s -> ResponseEntity.ok(toDTO(s)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ConceptSourceDTO> update(@PathVariable Integer id, @RequestBody ConceptSourceDTO dto) {
        Optional<ConceptSource> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        ConceptSource source = existing.get();
        source.setName(dto.getName());
        source.setDescription(dto.getDescription());
        source.setHl7Code(dto.getHl7Code());
        ConceptSource updated = service.update(source);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private ConceptSourceDTO toDTO(ConceptSource source) {
        ConceptSourceDTO dto = new ConceptSourceDTO();
        dto.setConceptSourceId(source.getConceptSourceId());
        dto.setName(source.getName());
        dto.setDescription(source.getDescription());
        dto.setHl7Code(source.getHl7Code());
        dto.setUniqueId(source.getUniqueId());
        dto.setRetired(source.getRetired());
        dto.setCreator(source.getCreator());
        dto.setDateCreated(source.getDateCreated());
        dto.setUuid(source.getUuid());
        return dto;
    }
}

