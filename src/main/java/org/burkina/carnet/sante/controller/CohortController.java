package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.CohortDTO;
import org.burkina.carnet.sante.entity.Cohort;
import org.burkina.carnet.sante.service.CohortService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cohorts")
public class CohortController {
    
    @Autowired
    private CohortService service;
    
    @PostMapping
    public ResponseEntity<CohortDTO> create(@RequestBody CohortDTO dto) {
        Cohort cohort = new Cohort();
        cohort.setName(dto.getName());
        cohort.setDescription(dto.getDescription());
        cohort.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        Cohort saved = service.save(cohort);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<CohortDTO>> findAll() {
        List<CohortDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CohortDTO> findById(@PathVariable Integer id) {
        Optional<Cohort> cohort = service.findById(id);
        return cohort.map(c -> ResponseEntity.ok(toDTO(c)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<CohortDTO> findByName(@PathVariable String name) {
        Optional<Cohort> cohort = service.findByName(name);
        return cohort.map(c -> ResponseEntity.ok(toDTO(c)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CohortDTO> update(@PathVariable Integer id, @RequestBody CohortDTO dto) {
        Optional<Cohort> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        Cohort cohort = existing.get();
        cohort.setName(dto.getName());
        cohort.setDescription(dto.getDescription());
        
        Cohort updated = service.update(cohort);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private CohortDTO toDTO(Cohort cohort) {
        CohortDTO dto = new CohortDTO();
        dto.setCohortId(cohort.getCohortId());
        dto.setName(cohort.getName());
        dto.setDescription(cohort.getDescription());
        dto.setVoided(cohort.getVoided());
        dto.setCreator(cohort.getCreator());
        dto.setDateCreated(cohort.getDateCreated());
        dto.setUuid(cohort.getUuid());
        return dto;
    }
}

