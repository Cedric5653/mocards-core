package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.VisitTypeDTO;
import org.burkina.carnet.sante.entity.VisitType;
import org.burkina.carnet.sante.service.VisitTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/visit-types")
public class VisitTypeController {
    @Autowired
    private VisitTypeService service;
    
    @PostMapping
    public ResponseEntity<VisitTypeDTO> create(@RequestBody VisitTypeDTO dto) {
        VisitType visitType = new VisitType();
        visitType.setName(dto.getName());
        visitType.setDescription(dto.getDescription());
        visitType.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        VisitType saved = service.save(visitType);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<VisitTypeDTO>> findAll() {
        List<VisitTypeDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<VisitTypeDTO> findById(@PathVariable Integer id) {
        Optional<VisitType> visitType = service.findById(id);
        return visitType.map(vt -> ResponseEntity.ok(toDTO(vt)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<VisitTypeDTO> update(@PathVariable Integer id, @RequestBody VisitTypeDTO dto) {
        Optional<VisitType> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        VisitType visitType = existing.get();
        visitType.setName(dto.getName());
        visitType.setDescription(dto.getDescription());
        VisitType updated = service.update(visitType);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private VisitTypeDTO toDTO(VisitType visitType) {
        VisitTypeDTO dto = new VisitTypeDTO();
        dto.setVisitTypeId(visitType.getVisitTypeId());
        dto.setName(visitType.getName());
        dto.setDescription(visitType.getDescription());
        dto.setUuid(visitType.getUuid());
        dto.setCreator(visitType.getCreator());
        dto.setDateCreated(visitType.getDateCreated());
        dto.setRetired(visitType.getRetired() != null ? visitType.getRetired() : false);
        dto.setRetireReason(visitType.getRetireReason());
        return dto;
    }
}

