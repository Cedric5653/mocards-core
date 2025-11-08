package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.ApiResponse;
import org.burkina.carnet.sante.dto.OrderCreateDTO;
import org.burkina.carnet.sante.entity.Order;
import org.burkina.carnet.sante.exception.ResourceNotFoundException;
import org.burkina.carnet.sante.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller REST pour les Ordres et Prescriptions
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    /**
     * Liste tous les ordres avec pagination
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeVoided) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Order> orderPage = orderService.findAll(pageable, includeVoided);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "orders");
        response.put("page", orderPage.getNumber());
        response.put("size", orderPage.getSize());
        response.put("totalElements", orderPage.getTotalElements());
        response.put("totalPages", orderPage.getTotalPages());
        response.put("results", orderPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtient un ordre par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getOrderById(@PathVariable Integer id) {
        Order order = orderService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "order");
        response.put("id", id);
        response.put("order", order);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtient un ordre par numéro
     */
    @GetMapping("/number/{orderNumber}")
    public ResponseEntity<Map<String, Object>> getOrderByNumber(@PathVariable String orderNumber) {
        Order order = orderService.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with number: " + orderNumber));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "order");
        response.put("orderNumber", orderNumber);
        response.put("order", order);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les ordres d'un patient
     */
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Map<String, Object>> getOrdersByPatient(
            @PathVariable Integer patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeVoided) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Order> orderPage = orderService.findByPatientId(patientId, pageable, includeVoided);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "orders");
        response.put("patientId", patientId);
        response.put("page", orderPage.getNumber());
        response.put("size", orderPage.getSize());
        response.put("totalElements", orderPage.getTotalElements());
        response.put("totalPages", orderPage.getTotalPages());
        response.put("results", orderPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les ordres actifs d'un patient
     */
    @GetMapping("/patient/{patientId}/active")
    public ResponseEntity<Map<String, Object>> getActiveOrdersByPatient(@PathVariable Integer patientId) {
        List<Order> orders = orderService.findActiveOrdersByPatient(patientId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "orders");
        response.put("patientId", patientId);
        response.put("active", true);
        response.put("count", orders.size());
        response.put("results", orders);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les ordres d'une consultation
     */
    @GetMapping("/encounter/{encounterId}")
    public ResponseEntity<Map<String, Object>> getOrdersByEncounter(@PathVariable Integer encounterId) {
        List<Order> orders = orderService.findOrdersByEncounter(encounterId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "orders");
        response.put("encounterId", encounterId);
        response.put("count", orders.size());
        response.put("results", orders);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les ordres d'un prescripteur
     */
    @GetMapping("/orderer/{ordererId}")
    public ResponseEntity<Map<String, Object>> getOrdersByOrderer(@PathVariable Integer ordererId) {
        List<Order> orders = orderService.findOrdersByOrderer(ordererId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "orders");
        response.put("ordererId", ordererId);
        response.put("count", orders.size());
        response.put("results", orders);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Crée un nouvel ordre
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createOrder(@Valid @RequestBody OrderCreateDTO dto) {
        Order order = orderService.createOrder(dto);
        
        ApiResponse response = ApiResponse.success("order", "/api/orders");
        response.addData("message", "Ordre créé avec succès");
        response.addData("order", order);
        
        return ResponseEntity.ok(response.getData());
    }
    
    /**
     * Arrête un ordre
     */
    @PutMapping("/{id}/discontinue")
    public ResponseEntity<Map<String, Object>> discontinueOrder(
            @PathVariable Integer id,
            @RequestParam Integer voidedBy,
            @RequestParam String reason) {
        
        orderService.discontinueOrder(id, voidedBy, reason);
        
        ApiResponse response = ApiResponse.success("order", "/api/orders");
        response.addData("message", "Ordre arrêté avec succès");
        response.addData("orderId", id);
        
        return ResponseEntity.ok(response.getData());
    }
    
    /**
     * Annule un ordre
     */
    @PutMapping("/{id}/void")
    public ResponseEntity<Map<String, Object>> voidOrder(
            @PathVariable Integer id,
            @RequestParam Integer voidedBy,
            @RequestParam String reason) {
        
        orderService.voidOrder(id, voidedBy, reason);
        
        ApiResponse response = ApiResponse.success("order", "/api/orders");
        response.addData("message", "Ordre annulé avec succès");
        response.addData("orderId", id);
        
        return ResponseEntity.ok(response.getData());
    }
    
    /**
     * Renouvelle un ordre
     */
    @PostMapping("/{previousOrderId}/renew")
    public ResponseEntity<Map<String, Object>> renewOrder(
            @PathVariable Integer previousOrderId,
            @Valid @RequestBody OrderCreateDTO dto) {
        
        Order order = orderService.renewOrder(previousOrderId, dto);
        
        ApiResponse response = ApiResponse.success("order", "/api/orders");
        response.addData("message", "Ordre renouvelé avec succès");
        response.addData("order", order);
        
        return ResponseEntity.ok(response.getData());
    }
}

