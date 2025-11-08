package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.DiagnosisDTO;
import org.burkina.carnet.sante.entity.Diagnosis;
import org.burkina.carnet.sante.service.DiagnosisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/diagnoses")
public class DiagnosisController {
    @Autowired
    private DiagnosisService service;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllDiagnoses() {
        List<Diagnosis> diagnoses = service.findAll();
        Map<String, Object> response = new HashMap<>();
        response.put("count", diagnoses.size());
        response.put("results", diagnoses);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Map<String, Object>> getDiagnosesByPatient(@PathVariable Integer patientId) {
        List<Diagnosis> diagnoses = service.findByPatientId(patientId);
        Map<String, Object> response = new HashMap<>();
        response.put("count", diagnoses.size());
        response.put("results", diagnoses);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Diagnosis> getDiagnosisById(@PathVariable Integer id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createDiagnosis(@RequestBody DiagnosisDTO dto) {
        Diagnosis diagnosis = new Diagnosis();
        diagnosis.setCreator(1);
        diagnosis.setVoided(false);
        diagnosis.setConfirmed(dto.getConfirmed());
        diagnosis.setPrimaryDiagnosis(dto.getPrimaryDiagnosis());
        diagnosis.setRank(dto.getRank());
        diagnosis.setCertainty(dto.getCertainty());
        diagnosis.setDiagnosisNonCoded(dto.getDiagnosisNonCoded());
        Diagnosis created = service.save(diagnosis);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Diagnostic créé");
        response.put("diagnosis", created);
        return ResponseEntity.ok(response);
    }
}

