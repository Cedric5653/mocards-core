package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.OrderGroupDTO;
import org.burkina.carnet.sante.entity.OrderGroup;
import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.entity.Encounter;
import org.burkina.carnet.sante.service.OrderGroupService;
import org.burkina.carnet.sante.service.PatientService;
import org.burkina.carnet.sante.service.EncounterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/order-groups")
public class OrderGroupController {
    @Autowired
    private OrderGroupService service;
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private EncounterService encounterService;
    
    @PostMapping
    public ResponseEntity<OrderGroupDTO> create(@RequestBody OrderGroupDTO dto) {
        OrderGroup orderGroup = new OrderGroup();
        
        if (dto.getPatientId() != null) {
            patientService.findById(dto.getPatientId()).ifPresent(orderGroup::setPatient);
        }
        
        if (dto.getEncounterId() != null) {
            encounterService.findById(dto.getEncounterId()).ifPresent(orderGroup::setEncounter);
        }
        
        orderGroup.setSortWeight(dto.getSortWeight());
        orderGroup.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        OrderGroup saved = service.save(orderGroup);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<OrderGroupDTO>> findAll() {
        List<OrderGroupDTO> dtos = service.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<OrderGroupDTO>> findByPatient(@PathVariable Integer patientId) {
        List<OrderGroupDTO> dtos = service.findByPatientId(patientId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/encounter/{encounterId}")
    public ResponseEntity<List<OrderGroupDTO>> findByEncounter(@PathVariable Integer encounterId) {
        List<OrderGroupDTO> dtos = service.findByEncounterId(encounterId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrderGroupDTO> findById(@PathVariable Integer id) {
        Optional<OrderGroup> orderGroup = service.findById(id);
        return orderGroup.map(og -> ResponseEntity.ok(toDTO(og)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<OrderGroupDTO> update(@PathVariable Integer id, @RequestBody OrderGroupDTO dto) {
        Optional<OrderGroup> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        OrderGroup orderGroup = existing.get();
        orderGroup.setSortWeight(dto.getSortWeight());
        
        OrderGroup updated = service.update(orderGroup);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private OrderGroupDTO toDTO(OrderGroup orderGroup) {
        OrderGroupDTO dto = new OrderGroupDTO();
        dto.setOrderGroupId(orderGroup.getOrderGroupId());
        dto.setPatientId(orderGroup.getPatient() != null ? orderGroup.getPatient().getPatientId() : null);
        dto.setEncounterId(orderGroup.getEncounter() != null ? orderGroup.getEncounter().getEncounterId() : null);
        dto.setOrderGroupReason(orderGroup.getOrderGroupReason() != null ? orderGroup.getOrderGroupReason().getConceptId() : null);
        dto.setParentOrderGroupId(orderGroup.getParentOrderGroup() != null ? orderGroup.getParentOrderGroup().getOrderGroupId() : null);
        dto.setPreviousOrderGroupId(orderGroup.getPreviousOrderGroup() != null ? orderGroup.getPreviousOrderGroup().getOrderGroupId() : null);
        dto.setSortWeight(orderGroup.getSortWeight());
        dto.setCreator(orderGroup.getCreator());
        dto.setDateCreated(orderGroup.getDateCreated());
        dto.setUuid(orderGroup.getUuid());
        return dto;
    }
}

