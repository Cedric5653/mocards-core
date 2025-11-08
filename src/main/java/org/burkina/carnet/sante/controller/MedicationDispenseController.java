package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.MedicationDispenseDTO;
import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/medication-dispenses")
public class MedicationDispenseController {
    @Autowired
    private MedicationDispenseService medicationDispenseService;
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private EncounterService encounterService;
    
    @Autowired
    private ConceptService conceptService;
    
    @Autowired
    private DrugService drugService;
    
    @Autowired
    private LocationService locationService;
    
    @Autowired
    private ProviderService providerService;
    
    @Autowired
    private DrugOrderService drugOrderService;
    
    @PostMapping
    public ResponseEntity<MedicationDispenseDTO> create(@RequestBody MedicationDispenseDTO dto) {
        MedicationDispense dispense = new MedicationDispense();
        
        patientService.findById(dto.getPatientId()).ifPresent(dispense::setPatient);
        encounterService.findById(dto.getEncounterId()).ifPresent(dispense::setEncounter);
        conceptService.findById(dto.getConceptId()).ifPresent(dispense::setConcept);
        drugService.findById(dto.getDrugId()).ifPresent(dispense::setDrug);
        locationService.findById(dto.getLocationId()).ifPresent(dispense::setLocation);
        providerService.findById(dto.getDispenserId()).ifPresent(dispense::setDispenser);
        drugOrderService.findById(dto.getDrugOrderId()).ifPresent(dispense::setDrugOrder);
        
        dispense.setQuantity(dto.getQuantity());
        dispense.setDose(dto.getDose());
        dispense.setAsNeeded(dto.getAsNeeded());
        dispense.setDosingInstructions(dto.getDosingInstructions());
        dispense.setWhenPrepared(dto.getWhenPrepared());
        dispense.setWhenHandedOver(dto.getWhenHandedOver());
        dispense.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        MedicationDispense saved = medicationDispenseService.save(dispense);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<MedicationDispenseDTO>> findAll() {
        List<MedicationDispenseDTO> dtos = medicationDispenseService.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<MedicationDispenseDTO>> findByPatient(@PathVariable Integer patientId) {
        List<MedicationDispenseDTO> dtos = medicationDispenseService.findByPatientId(patientId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/drug/{drugId}")
    public ResponseEntity<List<MedicationDispenseDTO>> findByDrug(@PathVariable Integer drugId) {
        List<MedicationDispenseDTO> dtos = medicationDispenseService.findByDrugId(drugId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MedicationDispenseDTO> findById(@PathVariable Integer id) {
        Optional<MedicationDispense> dispense = medicationDispenseService.findById(id);
        return dispense.map(d -> ResponseEntity.ok(toDTO(d)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MedicationDispenseDTO> update(@PathVariable Integer id, @RequestBody MedicationDispenseDTO dto) {
        Optional<MedicationDispense> existing = medicationDispenseService.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        MedicationDispense dispense = existing.get();
        dispense.setQuantity(dto.getQuantity());
        dispense.setDose(dto.getDose());
        dispense.setAsNeeded(dto.getAsNeeded());
        dispense.setDosingInstructions(dto.getDosingInstructions());
        dispense.setWhenPrepared(dto.getWhenPrepared());
        dispense.setWhenHandedOver(dto.getWhenHandedOver());
        
        MedicationDispense updated = medicationDispenseService.update(dispense);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!medicationDispenseService.findById(id).isPresent()) return ResponseEntity.notFound().build();
        medicationDispenseService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private MedicationDispenseDTO toDTO(MedicationDispense dispense) {
        MedicationDispenseDTO dto = new MedicationDispenseDTO();
        dto.setMedicationDispenseId(dispense.getMedicationDispenseId());
        dto.setPatientId(dispense.getPatient() != null ? dispense.getPatient().getPatientId() : null);
        dto.setEncounterId(dispense.getEncounter() != null ? dispense.getEncounter().getEncounterId() : null);
        dto.setConceptId(dispense.getConcept() != null ? dispense.getConcept().getConceptId() : null);
        dto.setDrugId(dispense.getDrug() != null ? dispense.getDrug().getDrugId() : null);
        dto.setLocationId(dispense.getLocation() != null ? dispense.getLocation().getLocationId() : null);
        dto.setDispenserId(dispense.getDispenser() != null ? dispense.getDispenser().getProviderId() : null);
        dto.setDrugOrderId(dispense.getDrugOrder() != null ? dispense.getDrugOrder().getOrderId() : null);
        dto.setStatusId(dispense.getStatus() != null ? dispense.getStatus().getConceptId() : null);
        dto.setStatusReasonId(dispense.getStatusReason() != null ? dispense.getStatusReason().getConceptId() : null);
        dto.setTypeId(dispense.getType() != null ? dispense.getType().getConceptId() : null);
        dto.setQuantity(dispense.getQuantity());
        dto.setDose(dispense.getDose());
        dto.setAsNeeded(dispense.getAsNeeded());
        dto.setDosingInstructions(dispense.getDosingInstructions());
        dto.setWhenPrepared(dispense.getWhenPrepared());
        dto.setWhenHandedOver(dispense.getWhenHandedOver());
        dto.setCreator(dispense.getCreator());
        dto.setDateCreated(dispense.getDateCreated());
        dto.setUuid(dispense.getUuid());
        return dto;
    }
}

