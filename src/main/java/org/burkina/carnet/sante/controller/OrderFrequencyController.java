package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.OrderFrequencyDTO;
import org.burkina.carnet.sante.entity.OrderFrequency;
import org.burkina.carnet.sante.service.OrderFrequencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/order-frequencies")
public class OrderFrequencyController {
    @Autowired
    private OrderFrequencyService service;
    
    @PostMapping
    public ResponseEntity<OrderFrequencyDTO> create(@RequestBody OrderFrequencyDTO dto) {
        OrderFrequency frequency = new OrderFrequency();
        frequency.setName(dto.getName());
        frequency.setDescription(dto.getDescription());
        frequency.setFrequencyPerDay(dto.getFrequencyPerDay());
        frequency.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        OrderFrequency saved = service.save(frequency);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<OrderFrequencyDTO>> findAll() {
        List<OrderFrequencyDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrderFrequencyDTO> findById(@PathVariable Integer id) {
        Optional<OrderFrequency> frequency = service.findById(id);
        return frequency.map(f -> ResponseEntity.ok(toDTO(f)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<OrderFrequencyDTO> update(@PathVariable Integer id, @RequestBody OrderFrequencyDTO dto) {
        Optional<OrderFrequency> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        OrderFrequency frequency = existing.get();
        frequency.setName(dto.getName());
        frequency.setDescription(dto.getDescription());
        frequency.setFrequencyPerDay(dto.getFrequencyPerDay());
        OrderFrequency updated = service.update(frequency);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private OrderFrequencyDTO toDTO(OrderFrequency frequency) {
        OrderFrequencyDTO dto = new OrderFrequencyDTO();
        dto.setOrderFrequencyId(frequency.getOrderFrequencyId());
        dto.setName(frequency.getName());
        dto.setDescription(frequency.getDescription());
        dto.setFrequencyPerDay(frequency.getFrequencyPerDay());
        dto.setConceptId(frequency.getConcept() != null ? frequency.getConcept().getConceptId() : null);
        dto.setRetired(frequency.getRetired());
        dto.setCreator(frequency.getCreator());
        dto.setDateCreated(frequency.getDateCreated());
        dto.setUuid(frequency.getUuid());
        return dto;
    }
}

