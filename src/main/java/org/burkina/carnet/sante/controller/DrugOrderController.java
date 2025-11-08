package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.DrugOrderDTO;
import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/drug-orders")
public class DrugOrderController {
    @Autowired
    private DrugOrderService drugOrderService;
    
    @Autowired
    private DrugService drugService;
    
    @PostMapping
    public ResponseEntity<DrugOrderDTO> create(@RequestBody DrugOrderDTO dto) {
        DrugOrder drugOrder = new DrugOrder();
        
        if (dto.getDrugId() != null) {
            drugService.findById(dto.getDrugId()).ifPresent(drugOrder::setDrug);
        }
        
        drugOrder.setDose(dto.getDose());
        drugOrder.setAsNeeded(dto.getAsNeeded());
        drugOrder.setDosingType(dto.getDosingType());
        drugOrder.setDosingInstructions(dto.getDosingInstructions());
        drugOrder.setDuration(dto.getDuration());
        drugOrder.setQuantity(dto.getQuantity());
        drugOrder.setDispenseAsWritten(dto.getDispenseAsWritten());
        drugOrder.setNumRefills(dto.getNumRefills());
        drugOrder.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        DrugOrder saved = drugOrderService.save(drugOrder);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<DrugOrderDTO>> findAll() {
        List<DrugOrderDTO> dtos = drugOrderService.findAll().stream()
            .map(this::toDTO)
            .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DrugOrderDTO> findById(@PathVariable Integer id) {
        Optional<DrugOrder> drugOrder = drugOrderService.findById(id);
        return drugOrder.map(doo -> ResponseEntity.ok(toDTO(doo)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<DrugOrderDTO> update(@PathVariable Integer id, @RequestBody DrugOrderDTO dto) {
        Optional<DrugOrder> existing = drugOrderService.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        DrugOrder drugOrder = existing.get();
        drugOrder.setDose(dto.getDose());
        drugOrder.setAsNeeded(dto.getAsNeeded());
        drugOrder.setDosingType(dto.getDosingType());
        drugOrder.setDosingInstructions(dto.getDosingInstructions());
        drugOrder.setDuration(dto.getDuration());
        drugOrder.setQuantity(dto.getQuantity());
        drugOrder.setDispenseAsWritten(dto.getDispenseAsWritten());
        drugOrder.setNumRefills(dto.getNumRefills());
        
        DrugOrder updated = drugOrderService.update(drugOrder);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!drugOrderService.findById(id).isPresent()) return ResponseEntity.notFound().build();
        drugOrderService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private DrugOrderDTO toDTO(DrugOrder drugOrder) {
        DrugOrderDTO dto = new DrugOrderDTO();
        dto.setOrderId(drugOrder.getOrderId());
        dto.setDrugId(drugOrder.getDrug() != null ? drugOrder.getDrug().getDrugId() : null);
        dto.setDose(drugOrder.getDose());
        dto.setAsNeeded(drugOrder.getAsNeeded());
        dto.setDosingType(drugOrder.getDosingType());
        dto.setDosingInstructions(drugOrder.getDosingInstructions());
        dto.setDuration(drugOrder.getDuration());
        dto.setQuantity(drugOrder.getQuantity());
        dto.setDispenseAsWritten(drugOrder.getDispenseAsWritten());
        dto.setNumRefills(drugOrder.getNumRefills());
        return dto;
    }
}

