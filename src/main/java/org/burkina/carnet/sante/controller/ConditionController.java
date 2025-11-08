package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.ConditionDTO;
import org.burkina.carnet.sante.entity.Condition;
import org.burkina.carnet.sante.service.ConditionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/conditions")
public class ConditionController {
    @Autowired
    private ConditionService service;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllConditions() {
        List<Condition> conditions = service.findAll();
        Map<String, Object> response = new HashMap<>();
        response.put("count", conditions.size());
        response.put("results", conditions);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Map<String, Object>> getConditionsByPatient(@PathVariable Integer patientId) {
        List<Condition> conditions = service.findByPatientId(patientId);
        Map<String, Object> response = new HashMap<>();
        response.put("count", conditions.size());
        response.put("results", conditions);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Condition> getConditionById(@PathVariable Integer id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createCondition(@RequestBody ConditionDTO dto) {
        Condition condition = new Condition();
        condition.setCreator(1);
        condition.setVoided(false);
        condition.setClinicalStatus(dto.getClinicalStatus());
        condition.setVerificationStatus(dto.getVerificationStatus());
        condition.setOnsetDate(dto.getOnsetDate());
        condition.setEndDate(dto.getEndDate());
        condition.setAdditionalDetail(dto.getAdditionalDetail());
        condition.setConditionNonCoded(dto.getConditionNonCoded());
        Condition created = service.save(condition);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Condition créée");
        response.put("condition", created);
        return ResponseEntity.ok(response);
    }
}

