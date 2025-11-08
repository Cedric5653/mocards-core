package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.EncounterProviderDTO;
import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/encounter-providers")
public class EncounterProviderController {
    @Autowired
    private EncounterProviderService encounterProviderService;
    
    @Autowired
    private EncounterService encounterService;
    
    @Autowired
    private ProviderService providerService;
    
    @Autowired
    private EncounterRoleService encounterRoleService;
    
    @PostMapping
    public ResponseEntity<EncounterProviderDTO> create(@RequestBody EncounterProviderDTO dto) {
        EncounterProvider encounterProvider = new EncounterProvider();
        
        encounterService.findById(dto.getEncounterId()).ifPresent(encounterProvider::setEncounter);
        providerService.findById(dto.getProviderId()).ifPresent(encounterProvider::setProvider);
        encounterRoleService.findById(dto.getEncounterRoleId()).ifPresent(encounterProvider::setEncounterRole);
        
        encounterProvider.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        EncounterProvider saved = encounterProviderService.save(encounterProvider);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<EncounterProviderDTO>> findAll() {
        List<EncounterProviderDTO> dtos = encounterProviderService.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/encounter/{encounterId}")
    public ResponseEntity<List<EncounterProviderDTO>> findByEncounter(@PathVariable Integer encounterId) {
        List<EncounterProviderDTO> dtos = encounterProviderService.findByEncounterId(encounterId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/provider/{providerId}")
    public ResponseEntity<List<EncounterProviderDTO>> findByProvider(@PathVariable Integer providerId) {
        List<EncounterProviderDTO> dtos = encounterProviderService.findByProviderId(providerId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EncounterProviderDTO> findById(@PathVariable Integer id) {
        Optional<EncounterProvider> encounterProvider = encounterProviderService.findById(id);
        return encounterProvider.map(ep -> ResponseEntity.ok(toDTO(ep)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!encounterProviderService.findById(id).isPresent()) return ResponseEntity.notFound().build();
        encounterProviderService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private EncounterProviderDTO toDTO(EncounterProvider encounterProvider) {
        EncounterProviderDTO dto = new EncounterProviderDTO();
        dto.setEncounterProviderId(encounterProvider.getEncounterProviderId());
        dto.setEncounterId(encounterProvider.getEncounter() != null ? encounterProvider.getEncounter().getEncounterId() : null);
        dto.setProviderId(encounterProvider.getProvider() != null ? encounterProvider.getProvider().getProviderId() : null);
        dto.setEncounterRoleId(encounterProvider.getEncounterRole() != null ? encounterProvider.getEncounterRole().getEncounterRoleId() : null);
        dto.setCreator(encounterProvider.getCreator());
        dto.setDateCreated(encounterProvider.getDateCreated());
        dto.setUuid(encounterProvider.getUuid());
        return dto;
    }
}

