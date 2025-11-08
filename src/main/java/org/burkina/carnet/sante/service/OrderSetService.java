package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.OrderSet;
import org.burkina.carnet.sante.repository.OrderSetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderSetService {
    
    @Autowired
    private OrderSetRepository repository;
    
    public OrderSet save(OrderSet orderSet) { return repository.save(orderSet); }
    public OrderSet update(OrderSet orderSet) { return repository.save(orderSet); }
    public Optional<OrderSet> findById(Integer id) { return repository.findById(id); }
    public Optional<OrderSet> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public Optional<OrderSet> findByName(String name) { return repository.findByName(name); }
    public List<OrderSet> findAll() { return repository.findAll(); }
    public List<OrderSet> findAllActive() { return repository.findByRetiredFalse(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

