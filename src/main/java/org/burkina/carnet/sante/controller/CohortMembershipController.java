package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.CohortMembershipDTO;
import org.burkina.carnet.sante.entity.CohortMembership;
import org.burkina.carnet.sante.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cohort-memberships")
public class CohortMembershipController {
    
    @Autowired
    private CohortMembershipService service;
    
    @Autowired
    private CohortService cohortService;
    
    @Autowired
    private PatientService patientService;
    
    @PostMapping
    public ResponseEntity<CohortMembershipDTO> create(@RequestBody CohortMembershipDTO dto) {
        CohortMembership membership = new CohortMembership();
        
        if (dto.getCohortId() != null) {
            cohortService.findById(dto.getCohortId()).ifPresent(membership::setCohort);
        }
        
        if (dto.getPatientId() != null) {
            patientService.findById(dto.getPatientId()).ifPresent(membership::setPatient);
        }
        
        membership.setStartDate(dto.getStartDate());
        membership.setEndDate(dto.getEndDate());
        membership.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        CohortMembership saved = service.save(membership);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<CohortMembershipDTO>> findAll() {
        List<CohortMembershipDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/cohort/{cohortId}")
    public ResponseEntity<List<CohortMembershipDTO>> findByCohort(@PathVariable Integer cohortId) {
        List<CohortMembershipDTO> dtos = service.findByCohortId(cohortId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<CohortMembershipDTO>> findByPatient(@PathVariable Integer patientId) {
        List<CohortMembershipDTO> dtos = service.findByPatientId(patientId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CohortMembershipDTO> findById(@PathVariable Integer id) {
        Optional<CohortMembership> membership = service.findById(id);
        return membership.map(m -> ResponseEntity.ok(toDTO(m)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CohortMembershipDTO> update(@PathVariable Integer id, @RequestBody CohortMembershipDTO dto) {
        Optional<CohortMembership> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        CohortMembership membership = existing.get();
        membership.setStartDate(dto.getStartDate());
        membership.setEndDate(dto.getEndDate());
        
        CohortMembership updated = service.update(membership);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private CohortMembershipDTO toDTO(CohortMembership membership) {
        CohortMembershipDTO dto = new CohortMembershipDTO();
        dto.setCohortMembershipId(membership.getCohortMembershipId());
        dto.setCohortId(membership.getCohort() != null ? membership.getCohort().getCohortId() : null);
        dto.setPatientId(membership.getPatient() != null ? membership.getPatient().getPatientId() : null);
        dto.setStartDate(membership.getStartDate());
        dto.setEndDate(membership.getEndDate());
        dto.setVoided(membership.getVoided());
        dto.setCreator(membership.getCreator());
        dto.setDateCreated(membership.getDateCreated());
        dto.setUuid(membership.getUuid());
        return dto;
    }
}

