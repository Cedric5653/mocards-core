package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.ProgramDTO;
import org.burkina.carnet.sante.entity.Program;
import org.burkina.carnet.sante.service.ProgramService;
import org.burkina.carnet.sante.service.ConceptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/programs")
public class ProgramController {
    
    @Autowired
    private ProgramService service;
    
    @Autowired
    private ConceptService conceptService;
    
    @PostMapping
    public ResponseEntity<ProgramDTO> create(@RequestBody ProgramDTO dto) {
        Program program = new Program();
        
        program.setName(dto.getName());
        program.setDescription(dto.getDescription());
        
        if (dto.getConceptId() != null) {
            conceptService.findById(dto.getConceptId()).ifPresent(program::setConcept);
        }
        
        if (dto.getOutcomesConceptId() != null) {
            conceptService.findById(dto.getOutcomesConceptId()).ifPresent(program::setOutcomesConcept);
        }
        
        program.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        Program saved = service.save(program);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<ProgramDTO>> findAll() {
        List<ProgramDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProgramDTO> findById(@PathVariable Integer id) {
        Optional<Program> program = service.findById(id);
        return program.map(p -> ResponseEntity.ok(toDTO(p)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<ProgramDTO> findByName(@PathVariable String name) {
        Optional<Program> program = service.findByName(name);
        return program.map(p -> ResponseEntity.ok(toDTO(p)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ProgramDTO> update(@PathVariable Integer id, @RequestBody ProgramDTO dto) {
        Optional<Program> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        Program program = existing.get();
        program.setName(dto.getName());
        program.setDescription(dto.getDescription());
        
        if (dto.getConceptId() != null) {
            conceptService.findById(dto.getConceptId()).ifPresent(program::setConcept);
        }
        
        if (dto.getOutcomesConceptId() != null) {
            conceptService.findById(dto.getOutcomesConceptId()).ifPresent(program::setOutcomesConcept);
        }
        
        Program updated = service.update(program);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private ProgramDTO toDTO(Program program) {
        ProgramDTO dto = new ProgramDTO();
        dto.setProgramId(program.getProgramId());
        dto.setName(program.getName());
        dto.setDescription(program.getDescription());
        dto.setConceptId(program.getConcept() != null ? program.getConcept().getConceptId() : null);
        dto.setOutcomesConceptId(program.getOutcomesConcept() != null ? program.getOutcomesConcept().getConceptId() : null);
        dto.setRetired(program.getRetired());
        dto.setCreator(program.getCreator());
        dto.setDateCreated(program.getDateCreated());
        dto.setUuid(program.getUuid());
        return dto;
    }
}

