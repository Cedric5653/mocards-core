package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

/**
 * OrderType - Types d'ordres MOCARD (Drug, Test, Service, etc.)
 */
@Entity
@Table(name = "order_type")
public class OrderType extends BaseMocardMetadata {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_type_id")
    private Integer orderTypeId;
    
    @Column(name = "name", nullable = false, length = 50)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "java_class_name", length = 255)
    private String javaClassName;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent")
    private OrderType parent;
    
    // Getters and Setters
    public Integer getOrderTypeId() { return orderTypeId; }
    public void setOrderTypeId(Integer orderTypeId) { this.orderTypeId = orderTypeId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getJavaClassName() { return javaClassName; }
    public void setJavaClassName(String javaClassName) { this.javaClassName = javaClassName; }
    
    public OrderType getParent() { return parent; }
    public void setParent(OrderType parent) { this.parent = parent; }
}

