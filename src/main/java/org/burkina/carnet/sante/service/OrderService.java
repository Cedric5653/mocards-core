package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.dto.OrderCreateDTO;
import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service de gestion des ordres et prescriptions
 */
@Service
@Transactional
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private EncounterRepository encounterRepository;
    
    @Autowired
    private ConceptRepository conceptRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Crée un nouvel ordre
     */
    public Order createOrder(OrderCreateDTO dto) {
        // Charger les entités liées
        Patient patient = patientRepository.findById(dto.getPatientId())
            .orElseThrow(() -> new RuntimeException("Patient not found: " + dto.getPatientId()));
        
        Concept concept = conceptRepository.findById(dto.getConceptId())
            .orElseThrow(() -> new RuntimeException("Concept not found: " + dto.getConceptId()));
        
        Encounter encounter = null;
        if (dto.getEncounterId() != null) {
            encounter = encounterRepository.findById(dto.getEncounterId())
                .orElseThrow(() -> new RuntimeException("Encounter not found: " + dto.getEncounterId()));
        }
        
        User orderer = null;
        if (dto.getOrdererId() != null) {
            orderer = userRepository.findById(dto.getOrdererId())
                .orElseThrow(() -> new RuntimeException("Orderer not found: " + dto.getOrdererId()));
        }
        
        Concept orderReason = null;
        if (dto.getOrderReasonId() != null) {
            orderReason = conceptRepository.findById(dto.getOrderReasonId())
                .orElseThrow(() -> new RuntimeException("Order reason not found: " + dto.getOrderReasonId()));
        }
        
        // Créer l'ordre
        Order order = new Order();
        order.setPatient(patient);
        order.setConcept(concept);
        order.setEncounter(encounter);
        order.setOrderer(orderer);
        order.setOrderType(dto.getOrderType());
        order.setInstructions(dto.getInstructions());
        order.setCommentToFulfiller(dto.getCommentToFulfiller());
        order.setAccessionNumber(dto.getAccessionNumber());
        order.setUrgency(dto.getUrgency());
        order.setSortWeight(dto.getSortWeight());
        order.setOrderReason(orderReason);
        order.setOrderReasonNonCoded(dto.getOrderReasonNonCoded());
        
        // Générer un numéro d'ordre unique
        order.setOrderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        
        // Dates
        order.setDateActivated(dto.getDateActivated() != null ? dto.getDateActivated() : LocalDateTime.now());
        order.setAutoExpireDate(dto.getAutoExpireDate());
        order.setScheduledDate(dto.getScheduledDate());
        
        order.setCreator(dto.getCreator());
        order.setDateCreated(LocalDateTime.now());
        
        return orderRepository.save(order);
    }
    
    public Optional<Order> findById(Integer orderId) {
        return orderRepository.findById(orderId);
    }
    
    public Optional<Order> findByUuid(String uuid) {
        return orderRepository.findByUuid(uuid);
    }
    
    public Optional<Order> findByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }
    
    public Page<Order> findAll(Pageable pageable, boolean includeVoided) {
        if (includeVoided) {
            return orderRepository.findAll(pageable);
        } else {
            return orderRepository.findByVoidedFalse(pageable);
        }
    }
    
    public Page<Order> findByPatientId(Integer patientId, Pageable pageable, boolean includeVoided) {
        if (includeVoided) {
            return orderRepository.findAll(pageable);
        } else {
            return orderRepository.findByPatientPatientIdAndVoidedFalse(patientId, pageable);
        }
    }
    
    public List<Order> findActiveOrdersByPatient(Integer patientId) {
        return orderRepository.findByPatientPatientIdAndVoidedFalseAndDateStoppedIsNull(patientId);
    }
    
    public List<Order> findOrdersByEncounter(Integer encounterId) {
        return orderRepository.findByEncounterEncounterId(encounterId);
    }
    
    public List<Order> findOrdersByOrderer(Integer ordererId) {
        return orderRepository.findByOrdererUserId(ordererId);
    }
    
    /**
     * Arrête un ordre
     */
    public void discontinueOrder(Integer orderId, Integer voidedBy, String reason) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
        
        order.setDateStopped(LocalDateTime.now());
        order.setVoided(false); // Ne pas marquer comme voided, juste arrêté
        
        orderRepository.save(order);
    }
    
    /**
     * Annule un ordre
     */
    public void voidOrder(Integer orderId, Integer voidedBy, String reason) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
        
        order.setVoided(true);
        order.setVoidedBy(voidedBy);
        order.setDateVoided(LocalDateTime.now());
        order.setVoidReason(reason);
        
        orderRepository.save(order);
    }
    
    /**
     * Renouvelle un ordre
     */
    public Order renewOrder(Integer previousOrderId, OrderCreateDTO dto) {
        Order previousOrder = orderRepository.findById(previousOrderId)
            .orElseThrow(() -> new RuntimeException("Previous order not found: " + previousOrderId));
        
        // Créer un nouvel ordre basé sur l'ancien
        Order newOrder = createOrder(dto);
        newOrder.setPreviousOrder(previousOrder);
        newOrder.setAction(Order.OrderAction.RENEW);
        
        return orderRepository.save(newOrder);
    }
    
    public Order save(Order order) {
        return orderRepository.save(order);
    }
}

