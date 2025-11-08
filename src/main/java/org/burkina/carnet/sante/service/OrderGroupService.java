package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderGroupService {
    
    @Autowired
    private OrderGroupRepository repository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private EncounterRepository encounterRepository;
    
    public OrderGroup save(OrderGroup orderGroup) {
        return repository.save(orderGroup);
    }
    
    public OrderGroup update(OrderGroup orderGroup) { return repository.save(orderGroup); }
    public Optional<OrderGroup> findById(Integer id) { return repository.findById(id); }
    public Optional<OrderGroup> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public List<OrderGroup> findByPatientId(Integer patientId) { return repository.findByPatient_PatientId(patientId); }
    public List<OrderGroup> findByEncounterId(Integer encounterId) { return repository.findByEncounter_EncounterId(encounterId); }
    public List<OrderGroup> findAll() { return repository.findAll(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

