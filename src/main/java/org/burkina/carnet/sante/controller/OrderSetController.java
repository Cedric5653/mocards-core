package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.OrderSetDTO;
import org.burkina.carnet.sante.entity.OrderSet;
import org.burkina.carnet.sante.service.OrderSetService;
import org.burkina.carnet.sante.service.ConceptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/order-sets")
public class OrderSetController {
    
    @Autowired
    private OrderSetService service;
    
    @Autowired
    private ConceptService conceptService;
    
    @PostMapping
    public ResponseEntity<OrderSetDTO> create(@RequestBody OrderSetDTO dto) {
        OrderSet orderSet = new OrderSet();
        
        orderSet.setName(dto.getName());
        orderSet.setDescription(dto.getDescription());
        
        if (dto.getOperator() != null) {
            try {
                orderSet.setOperator(OrderSet.Operator.valueOf(dto.getOperator()));
            } catch (IllegalArgumentException e) {
                orderSet.setOperator(OrderSet.Operator.ANY);
            }
        }
        
        if (dto.getCategoryConceptId() != null) {
            conceptService.findById(dto.getCategoryConceptId()).ifPresent(orderSet::setCategory);
        }
        
        orderSet.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        OrderSet saved = service.save(orderSet);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<OrderSetDTO>> findAll() {
        List<OrderSetDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrderSetDTO> findById(@PathVariable Integer id) {
        Optional<OrderSet> orderSet = service.findById(id);
        return orderSet.map(os -> ResponseEntity.ok(toDTO(os)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<OrderSetDTO> update(@PathVariable Integer id, @RequestBody OrderSetDTO dto) {
        Optional<OrderSet> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        OrderSet orderSet = existing.get();
        orderSet.setName(dto.getName());
        orderSet.setDescription(dto.getDescription());
        
        if (dto.getOperator() != null) {
            try {
                orderSet.setOperator(OrderSet.Operator.valueOf(dto.getOperator()));
            } catch (IllegalArgumentException e) {
                // Keep existing operator
            }
        }
        
        OrderSet updated = service.update(orderSet);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private OrderSetDTO toDTO(OrderSet orderSet) {
        OrderSetDTO dto = new OrderSetDTO();
        dto.setOrderSetId(orderSet.getOrderSetId());
        dto.setName(orderSet.getName());
        dto.setDescription(orderSet.getDescription());
        dto.setOperator(orderSet.getOperator() != null ? orderSet.getOperator().name() : null);
        dto.setCategoryConceptId(orderSet.getCategory() != null ? orderSet.getCategory().getConceptId() : null);
        dto.setRetired(orderSet.getRetired());
        dto.setCreator(orderSet.getCreator());
        dto.setDateCreated(orderSet.getDateCreated());
        dto.setUuid(orderSet.getUuid());
        return dto;
    }
}

