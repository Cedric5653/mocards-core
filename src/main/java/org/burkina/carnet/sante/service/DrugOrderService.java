package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.DrugOrder;
import org.burkina.carnet.sante.repository.DrugOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DrugOrderService {
    @Autowired
    private DrugOrderRepository repository;
    
    public DrugOrder save(DrugOrder drugOrder) { return repository.save(drugOrder); }
    public DrugOrder update(DrugOrder drugOrder) { return repository.save(drugOrder); }
    public Optional<DrugOrder> findById(Integer id) { return repository.findById(id); }
    public List<DrugOrder> findAll() { return repository.findAll(); }
    public void delete(Integer id) { repository.deleteById(id); }
}


