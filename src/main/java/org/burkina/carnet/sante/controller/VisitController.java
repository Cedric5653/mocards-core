package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.ApiResponse;
import org.burkina.carnet.sante.entity.Visit;
import org.burkina.carnet.sante.service.VisitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/visits")
public class VisitController {
    
    @Autowired
    private VisitService visitService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllVisits() {
        List<Visit> visits = visitService.findAll();
        
        ApiResponse response = ApiResponse.success("visits", "/api/visits");
        response.addData("count", visits.size());
        response.addData("results", visits);
        
        return ResponseEntity.ok(convertToMap(response));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getVisitById(@PathVariable Integer id) {
        return visitService.findById(id)
            .map(visit -> {
                ApiResponse response = ApiResponse.success("visit", "/api/visits/" + id);
                response.addData("visit", visit);
                return ResponseEntity.ok(convertToMap(response));
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Map<String, Object>> getVisitsByPatient(@PathVariable Integer patientId) {
        List<Visit> visits = visitService.findByPatientId(patientId);
        
        ApiResponse response = ApiResponse.success("visits", "/api/visits/patient/" + patientId);
        response.addData("patientId", patientId);
        response.addData("count", visits.size());
        response.addData("results", visits);
        
        return ResponseEntity.ok(convertToMap(response));
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createVisit(@Valid @RequestBody org.burkina.carnet.sante.dto.VisitCreateDTO dto) {
        Visit visit = visitService.createVisit(
            dto.getPatientId(),
            dto.getVisitType(),
            dto.getLocationId(),
            dto.getCreator()
        );
        
        ApiResponse response = ApiResponse.success("visit", "/api/visits");
        response.addData("message", "Visit créé avec succès");
        response.addData("visit", visit);
        
        return ResponseEntity.ok(convertToMap(response));
    }
    
    @PutMapping("/{id}/end")
    public ResponseEntity<Map<String, Object>> endVisit(@PathVariable Integer id) {
        try {
            Visit visit = visitService.endVisit(id, LocalDateTime.now());
            
            ApiResponse response = ApiResponse.success("visit", "/api/visits/" + id + "/end");
            response.addData("message", "Visit terminé avec succès");
            response.addData("visit", visit);
            
            return ResponseEntity.ok(convertToMap(response));
        } catch (Exception e) {
            ApiResponse response = ApiResponse.error("visit", "/api/visits/" + id + "/end", 
                                                    "Erreur: " + e.getMessage());
            return ResponseEntity.badRequest().body(convertToMap(response));
        }
    }
    
    private Map<String, Object> convertToMap(ApiResponse response) {
        Map<String, Object> map = new HashMap<>();
        map.put("resource", response.getResource());
        map.put("path", response.getPath());
        map.put("timestamp", response.getTimestamp());
        map.putAll(response.getData());
        return map;
    }
}

