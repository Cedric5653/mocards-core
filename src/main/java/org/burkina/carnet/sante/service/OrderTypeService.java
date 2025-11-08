package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.OrderType;
import org.burkina.carnet.sante.repository.OrderTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderTypeService {
    
    @Autowired
    private OrderTypeRepository repository;
    
    public OrderType save(OrderType orderType) { return repository.save(orderType); }
    public OrderType update(OrderType orderType) { return repository.save(orderType); }
    public Optional<OrderType> findById(Integer id) { return repository.findById(id); }
    public Optional<OrderType> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public Optional<OrderType> findByName(String name) { return repository.findByName(name); }
    public List<OrderType> findAll() { return repository.findAll(); }
    public List<OrderType> findAllActive() { return repository.findByRetiredFalse(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

