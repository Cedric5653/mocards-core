package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.PatientProgramDTO;
import org.burkina.carnet.sante.entity.PatientProgram;
import org.burkina.carnet.sante.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/patient-programs")
public class PatientProgramController {
    
    @Autowired
    private PatientProgramService service;
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private ProgramService programService;
    
    @Autowired
    private LocationService locationService;
    
    @Autowired
    private ConceptService conceptService;
    
    @PostMapping
    public ResponseEntity<PatientProgramDTO> create(@RequestBody PatientProgramDTO dto) {
        PatientProgram patientProgram = new PatientProgram();
        
        if (dto.getPatientId() != null) {
            patientService.findById(dto.getPatientId()).ifPresent(patientProgram::setPatient);
        }
        
        if (dto.getProgramId() != null) {
            programService.findById(dto.getProgramId()).ifPresent(patientProgram::setProgram);
        }
        
        if (dto.getLocationId() != null) {
            locationService.findById(dto.getLocationId()).ifPresent(patientProgram::setLocation);
        }
        
        if (dto.getOutcomeConceptId() != null) {
            conceptService.findById(dto.getOutcomeConceptId()).ifPresent(patientProgram::setOutcome);
        }
        
        patientProgram.setDateEnrolled(dto.getDateEnrolled());
        patientProgram.setDateCompleted(dto.getDateCompleted());
        patientProgram.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        PatientProgram saved = service.save(patientProgram);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<PatientProgramDTO>> findAll() {
        List<PatientProgramDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<PatientProgramDTO>> findByPatient(@PathVariable Integer patientId) {
        List<PatientProgramDTO> dtos = service.findByPatientId(patientId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/program/{programId}")
    public ResponseEntity<List<PatientProgramDTO>> findByProgram(@PathVariable Integer programId) {
        List<PatientProgramDTO> dtos = service.findByProgramId(programId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PatientProgramDTO> findById(@PathVariable Integer id) {
        Optional<PatientProgram> patientProgram = service.findById(id);
        return patientProgram.map(pp -> ResponseEntity.ok(toDTO(pp)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PatientProgramDTO> update(@PathVariable Integer id, @RequestBody PatientProgramDTO dto) {
        Optional<PatientProgram> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        PatientProgram patientProgram = existing.get();
        patientProgram.setDateEnrolled(dto.getDateEnrolled());
        patientProgram.setDateCompleted(dto.getDateCompleted());
        
        if (dto.getOutcomeConceptId() != null) {
            conceptService.findById(dto.getOutcomeConceptId()).ifPresent(patientProgram::setOutcome);
        }
        
        PatientProgram updated = service.update(patientProgram);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private PatientProgramDTO toDTO(PatientProgram patientProgram) {
        PatientProgramDTO dto = new PatientProgramDTO();
        dto.setPatientProgramId(patientProgram.getPatientProgramId());
        dto.setPatientId(patientProgram.getPatient() != null ? patientProgram.getPatient().getPatientId() : null);
        dto.setProgramId(patientProgram.getProgram() != null ? patientProgram.getProgram().getProgramId() : null);
        dto.setLocationId(patientProgram.getLocation() != null ? patientProgram.getLocation().getLocationId() : null);
        dto.setDateEnrolled(patientProgram.getDateEnrolled());
        dto.setDateCompleted(patientProgram.getDateCompleted());
        dto.setOutcomeConceptId(patientProgram.getOutcome() != null ? patientProgram.getOutcome().getConceptId() : null);
        dto.setVoided(patientProgram.getVoided());
        dto.setCreator(patientProgram.getCreator());
        dto.setDateCreated(patientProgram.getDateCreated());
        dto.setUuid(patientProgram.getUuid());
        return dto;
    }
}

