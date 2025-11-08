package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.PatientIdentifierTypeDTO;
import org.burkina.carnet.sante.entity.PatientIdentifierType;
import org.burkina.carnet.sante.service.PatientIdentifierTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patient-identifier-types")
public class PatientIdentifierTypeController {
    
    @Autowired
    private PatientIdentifierTypeService service;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllTypes() {
        List<PatientIdentifierType> types = service.findAll();
        Map<String, Object> response = new HashMap<>();
        response.put("count", types.size());
        response.put("results", types);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PatientIdentifierType> getTypeById(@PathVariable Integer id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createType(@RequestBody PatientIdentifierTypeDTO dto) {
        PatientIdentifierType type = new PatientIdentifierType();
        type.setName(dto.getName());
        type.setDescription(dto.getDescription());
        type.setFormat(dto.getFormat());
        type.setCheckDigit(dto.getCheckDigit());
        type.setValidator(dto.getValidator());
        type.setRequired(dto.getRequired());
        type.setCreator(1);
        type.setRetired(false);
        PatientIdentifierType created = service.save(type);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Type d'identifiant créé");
        response.put("patientIdentifierType", created);
        return ResponseEntity.ok(response);
    }
}

