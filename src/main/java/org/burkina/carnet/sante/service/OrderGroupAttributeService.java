package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.OrderGroupAttribute;
import org.burkina.carnet.sante.repository.OrderGroupAttributeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderGroupAttributeService {
    
    @Autowired
    private OrderGroupAttributeRepository repository;
    
    @Autowired
    private OrderGroupService orderGroupService;
    
    public OrderGroupAttribute save(OrderGroupAttribute attribute) {
        return repository.save(attribute);
    }
    
    public OrderGroupAttribute update(OrderGroupAttribute attribute) { return repository.save(attribute); }
    public Optional<OrderGroupAttribute> findById(Integer id) { return repository.findById(id); }
    public Optional<OrderGroupAttribute> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public List<OrderGroupAttribute> findByOrderGroupId(Integer orderGroupId) { return repository.findByOrderGroup_OrderGroupId(orderGroupId); }
    public List<OrderGroupAttribute> findAll() { return repository.findAll(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

