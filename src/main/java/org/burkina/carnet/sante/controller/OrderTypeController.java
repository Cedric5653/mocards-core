package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.OrderTypeDTO;
import org.burkina.carnet.sante.entity.OrderType;
import org.burkina.carnet.sante.service.OrderTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/order-types")
public class OrderTypeController {
    @Autowired
    private OrderTypeService service;
    
    @PostMapping
    public ResponseEntity<OrderTypeDTO> create(@RequestBody OrderTypeDTO dto) {
        OrderType orderType = new OrderType();
        orderType.setName(dto.getName());
        orderType.setDescription(dto.getDescription());
        orderType.setJavaClassName(dto.getJavaClassName());
        orderType.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        OrderType saved = service.save(orderType);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<OrderTypeDTO>> findAll() {
        List<OrderTypeDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrderTypeDTO> findById(@PathVariable Integer id) {
        Optional<OrderType> orderType = service.findById(id);
        return orderType.map(ot -> ResponseEntity.ok(toDTO(ot)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<OrderTypeDTO> update(@PathVariable Integer id, @RequestBody OrderTypeDTO dto) {
        Optional<OrderType> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        OrderType orderType = existing.get();
        orderType.setName(dto.getName());
        orderType.setDescription(dto.getDescription());
        OrderType updated = service.update(orderType);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private OrderTypeDTO toDTO(OrderType orderType) {
        OrderTypeDTO dto = new OrderTypeDTO();
        dto.setOrderTypeId(orderType.getOrderTypeId());
        dto.setName(orderType.getName());
        dto.setDescription(orderType.getDescription());
        dto.setJavaClassName(orderType.getJavaClassName());
        dto.setParentId(orderType.getParent() != null ? orderType.getParent().getOrderTypeId() : null);
        dto.setRetired(orderType.getRetired());
        dto.setCreator(orderType.getCreator());
        dto.setDateCreated(orderType.getDateCreated());
        dto.setUuid(orderType.getUuid());
        return dto;
    }
}

