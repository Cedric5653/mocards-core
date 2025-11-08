package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.OrderSetMemberDTO;
import org.burkina.carnet.sante.entity.OrderSetMember;
import org.burkina.carnet.sante.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/order-set-members")
public class OrderSetMemberController {
    
    @Autowired
    private OrderSetMemberService service;
    
    @Autowired
    private OrderSetService orderSetService;
    
    @Autowired
    private OrderTypeService orderTypeService;
    
    @Autowired
    private ConceptService conceptService;
    
    @PostMapping
    public ResponseEntity<OrderSetMemberDTO> create(@RequestBody OrderSetMemberDTO dto) {
        OrderSetMember member = new OrderSetMember();
        
        if (dto.getOrderSetId() != null) {
            orderSetService.findById(dto.getOrderSetId()).ifPresent(member::setOrderSet);
        }
        
        if (dto.getOrderTypeId() != null) {
            orderTypeService.findById(dto.getOrderTypeId()).ifPresent(member::setOrderType);
        }
        
        if (dto.getConceptId() != null) {
            conceptService.findById(dto.getConceptId()).ifPresent(member::setConcept);
        }
        
        member.setOrderTemplate(dto.getOrderTemplate());
        member.setOrderTemplateType(dto.getOrderTemplateType());
        member.setSortWeight(dto.getSortWeight());
        member.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        
        OrderSetMember saved = service.save(member);
        return ResponseEntity.ok(toDTO(saved));
    }
    
    @GetMapping
    public ResponseEntity<List<OrderSetMemberDTO>> findAll() {
        List<OrderSetMemberDTO> dtos = service.findAllActive().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/order-set/{orderSetId}")
    public ResponseEntity<List<OrderSetMemberDTO>> findByOrderSet(@PathVariable Integer orderSetId) {
        List<OrderSetMemberDTO> dtos = service.findByOrderSetId(orderSetId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrderSetMemberDTO> findById(@PathVariable Integer id) {
        Optional<OrderSetMember> member = service.findById(id);
        return member.map(m -> ResponseEntity.ok(toDTO(m)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<OrderSetMemberDTO> update(@PathVariable Integer id, @RequestBody OrderSetMemberDTO dto) {
        Optional<OrderSetMember> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        
        OrderSetMember member = existing.get();
        member.setOrderTemplate(dto.getOrderTemplate());
        member.setOrderTemplateType(dto.getOrderTemplateType());
        member.setSortWeight(dto.getSortWeight());
        
        OrderSetMember updated = service.update(member);
        return ResponseEntity.ok(toDTO(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    private OrderSetMemberDTO toDTO(OrderSetMember member) {
        OrderSetMemberDTO dto = new OrderSetMemberDTO();
        dto.setOrderSetMemberId(member.getOrderSetMemberId());
        dto.setOrderSetId(member.getOrderSet() != null ? member.getOrderSet().getOrderSetId() : null);
        dto.setOrderTypeId(member.getOrderType() != null ? member.getOrderType().getOrderTypeId() : null);
        dto.setConceptId(member.getConcept() != null ? member.getConcept().getConceptId() : null);
        dto.setOrderTemplate(member.getOrderTemplate());
        dto.setOrderTemplateType(member.getOrderTemplateType());
        dto.setSortWeight(member.getSortWeight());
        dto.setRetired(member.getRetired());
        dto.setCreator(member.getCreator());
        dto.setDateCreated(member.getDateCreated());
        dto.setUuid(member.getUuid());
        return dto;
    }
}

