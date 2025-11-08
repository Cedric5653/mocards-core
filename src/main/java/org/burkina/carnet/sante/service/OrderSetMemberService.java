package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.OrderSetMember;
import org.burkina.carnet.sante.repository.OrderSetMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderSetMemberService {
    
    @Autowired
    private OrderSetMemberRepository repository;
    
    public OrderSetMember save(OrderSetMember member) { return repository.save(member); }
    public OrderSetMember update(OrderSetMember member) { return repository.save(member); }
    public Optional<OrderSetMember> findById(Integer id) { return repository.findById(id); }
    public Optional<OrderSetMember> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public List<OrderSetMember> findByOrderSetId(Integer orderSetId) { return repository.findByOrderSet_OrderSetId(orderSetId); }
    public List<OrderSetMember> findAll() { return repository.findAll(); }
    public List<OrderSetMember> findAllActive() { return repository.findByRetiredFalse(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

