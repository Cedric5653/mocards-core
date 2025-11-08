package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.EncounterRoleDTO;
import org.burkina.carnet.sante.entity.EncounterRole;
import org.burkina.carnet.sante.service.EncounterRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/encounter-roles")
public class EncounterRoleController {
    @Autowired
    private EncounterRoleService service;
    
    @PostMapping
    public ResponseEntity<EncounterRoleDTO> create(@RequestBody EncounterRoleDTO dto) {
        EncounterRole role = new EncounterRole();
        role.setName(dto.getName());
        role.setDescription(dto.getDescription());
        role.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        EncounterRole saved = service.save(role);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<EncounterRoleDTO>> findAll() {
        List<EncounterRoleDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EncounterRoleDTO> findById(@PathVariable Integer id) {
        Optional<EncounterRole> role = service.findById(id);
        return role.map(r -> ResponseEntity.ok(toDTO(r)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<EncounterRoleDTO> update(@PathVariable Integer id, @RequestBody EncounterRoleDTO dto) {
        Optional<EncounterRole> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        EncounterRole role = existing.get();
        role.setName(dto.getName());
        role.setDescription(dto.getDescription());
        EncounterRole updated = service.update(role);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private EncounterRoleDTO toDTO(EncounterRole role) {
        EncounterRoleDTO dto = new EncounterRoleDTO();
        dto.setEncounterRoleId(role.getEncounterRoleId());
        dto.setName(role.getName());
        dto.setDescription(role.getDescription());
        dto.setUuid(role.getUuid());
        dto.setCreator(role.getCreator());
        dto.setDateCreated(role.getDateCreated());
        dto.setRetired(role.getRetired() != null ? role.getRetired() : false);
        dto.setRetireReason(null); // Not in entity
        return dto;
    }
}

