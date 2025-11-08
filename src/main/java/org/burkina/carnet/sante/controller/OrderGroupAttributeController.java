package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.OrderGroupAttributeDTO;
import org.burkina.carnet.sante.entity.OrderGroupAttribute;
import org.burkina.carnet.sante.service.OrderGroupAttributeService;
import org.burkina.carnet.sante.service.OrderGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/order-group-attributes")
public class OrderGroupAttributeController {
    @Autowired
    private OrderGroupAttributeService service;
    
    @Autowired
    private OrderGroupService orderGroupService;
    
    @PostMapping
    public ResponseEntity<OrderGroupAttributeDTO> create(@RequestBody OrderGroupAttributeDTO dto) {
        OrderGroupAttribute attribute = new OrderGroupAttribute();
        
        if (dto.getOrderGroupId() != null) {
            orderGroupService.findById(dto.getOrderGroupId()).ifPresent(attribute::setOrderGroup);
        }
        
        attribute.setAttributeType(dto.getAttributeType());
        attribute.setValue(dto.getValue());
        attribute.setPreferred(dto.getPreferred());
        attribute.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        OrderGroupAttribute saved = service.save(attribute);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<OrderGroupAttributeDTO>> findAll() {
        List<OrderGroupAttributeDTO> dtos = service.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/order-group/{orderGroupId}")
    public ResponseEntity<List<OrderGroupAttributeDTO>> findByOrderGroup(@PathVariable Integer orderGroupId) {
        List<OrderGroupAttributeDTO> dtos = service.findByOrderGroupId(orderGroupId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrderGroupAttributeDTO> findById(@PathVariable Integer id) {
        Optional<OrderGroupAttribute> attribute = service.findById(id);
        return attribute.map(a -> ResponseEntity.ok(toDTO(a)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private OrderGroupAttributeDTO toDTO(OrderGroupAttribute attribute) {
        OrderGroupAttributeDTO dto = new OrderGroupAttributeDTO();
        dto.setOrderGroupAttributeId(attribute.getOrderGroupAttributeId());
        dto.setOrderGroupId(attribute.getOrderGroup() != null ? attribute.getOrderGroup().getOrderGroupId() : null);
        dto.setAttributeType(attribute.getAttributeType());
        dto.setValue(attribute.getValue());
        dto.setPreferred(attribute.getPreferred());
        dto.setCreator(attribute.getCreator());
        dto.setDateCreated(attribute.getDateCreated());
        dto.setUuid(attribute.getUuid());
        return dto;
    }
}

