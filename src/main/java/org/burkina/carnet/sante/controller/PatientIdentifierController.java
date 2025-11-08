package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.PatientIdentifierDTO;
import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.entity.PatientIdentifier;
import org.burkina.carnet.sante.entity.PatientIdentifierType;
import org.burkina.carnet.sante.entity.Location;
import org.burkina.carnet.sante.repository.PatientRepository;
import org.burkina.carnet.sante.repository.LocationRepository;
import org.burkina.carnet.sante.service.PatientIdentifierService;
import org.burkina.carnet.sante.service.PatientIdentifierTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patient-identifiers")
public class PatientIdentifierController {
    
    @Autowired
    private PatientIdentifierService service;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private LocationRepository locationRepository;
    
    @Autowired
    private PatientIdentifierTypeService typeService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllIdentifiers() {
        List<PatientIdentifier> identifiers = service.findAll();
        Map<String, Object> response = new HashMap<>();
        response.put("count", identifiers.size());
        response.put("results", identifiers);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Map<String, Object>> getIdentifiersByPatient(@PathVariable Integer patientId) {
        List<PatientIdentifier> identifiers = service.findByPatientId(patientId);
        Map<String, Object> response = new HashMap<>();
        response.put("count", identifiers.size());
        response.put("results", identifiers);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createIdentifier(@RequestBody PatientIdentifierDTO dto) {
        Patient patient = patientRepository.findById(dto.getPatientId())
            .orElseThrow(() -> new RuntimeException("Patient non trouvé"));
        PatientIdentifierType type = typeService.findById(dto.getIdentifierTypeId())
            .orElseThrow(() -> new RuntimeException("Type d'identifiant non trouvé"));
        PatientIdentifier identifier = new PatientIdentifier();
        identifier.setPatient(patient);
        identifier.setIdentifierType(type);
        identifier.setIdentifier(dto.getIdentifier());
        identifier.setPreferred(dto.getPreferred());
        identifier.setCreator(1);
        identifier.setVoided(false);
        if (dto.getLocationId() != null) {
            locationRepository.findById(dto.getLocationId()).ifPresent(identifier::setLocation);
        }
        PatientIdentifier created = service.save(identifier);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Identifiant créé");
        response.put("patientIdentifier", created);
        return ResponseEntity.ok(response);
    }
}

