package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.OrderFrequency;
import org.burkina.carnet.sante.repository.OrderFrequencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderFrequencyService {
    
    @Autowired
    private OrderFrequencyRepository repository;
    
    public OrderFrequency save(OrderFrequency frequency) { return repository.save(frequency); }
    public OrderFrequency update(OrderFrequency frequency) { return repository.save(frequency); }
    public Optional<OrderFrequency> findById(Integer id) { return repository.findById(id); }
    public Optional<OrderFrequency> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public Optional<OrderFrequency> findByName(String name) { return repository.findByName(name); }
    public List<OrderFrequency> findAll() { return repository.findAll(); }
    public List<OrderFrequency> findAllActive() { return repository.findByRetiredFalse(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

