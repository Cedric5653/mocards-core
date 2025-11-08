package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.PatientCreateDTO;
import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.exception.ResourceNotFoundException;
import org.burkina.carnet.sante.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller REST pour la gestion des patients
 */
@RestController
@RequestMapping("/api/patients")
public class PatientController {
    
    @Autowired
    private PatientService patientService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy) {
        
        Pageable pageable = sortBy != null ? 
            PageRequest.of(page, size, Sort.by(sortBy)) : 
            PageRequest.of(page, size);
        
        Page<Patient> patientPage = patientService.findAll(pageable);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "patients");
        response.put("page", patientPage.getNumber());
        response.put("size", patientPage.getSize());
        response.put("totalElements", patientPage.getTotalElements());
        response.put("totalPages", patientPage.getTotalPages());
        response.put("results", patientPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getPatientById(@PathVariable Integer id) {
        Patient patient = patientService.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "patient");
        response.put("id", id);
        response.put("patient", patient);
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createPatient(@Valid @RequestBody PatientCreateDTO dto) {
        Patient patient = patientService.createPatient(dto.getPatientIdentifier(), dto.getCreator());
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "patient");
        response.put("message", "Patient créé avec succès");
        response.put("patient", patient);
        
        return ResponseEntity.ok(response);
    }
}

