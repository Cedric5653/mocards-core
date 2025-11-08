package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.PatientIdentifierType;
import org.burkina.carnet.sante.repository.PatientIdentifierTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PatientIdentifierTypeService {
    
    @Autowired
    private PatientIdentifierTypeRepository repository;
    
    public PatientIdentifierType save(PatientIdentifierType type) {
        return repository.save(type);
    }
    
    public PatientIdentifierType update(PatientIdentifierType type) {
        return repository.save(type);
    }
    
    public Optional<PatientIdentifierType> findById(Integer id) {
        return repository.findById(id);
    }
    
    public Optional<PatientIdentifierType> findByUuid(String uuid) {
        return repository.findByUuid(uuid);
    }
    
    public Optional<PatientIdentifierType> findByName(String name) {
        return repository.findByName(name);
    }
    
    public List<PatientIdentifierType> findAll() {
        return repository.findAll();
    }
    
    public List<PatientIdentifierType> findAllActive() {
        return repository.findByRetiredFalse();
    }
    
    public List<PatientIdentifierType> findRequired() {
        return repository.findByRequiredTrue();
    }
    
    public void delete(Integer id) {
        repository.deleteById(id);
    }
    
    public PatientIdentifierType retire(Integer id, String reason) {
        Optional<PatientIdentifierType> typeOpt = repository.findById(id);
        if (typeOpt.isPresent()) {
            PatientIdentifierType type = typeOpt.get();
            type.setRetired(true);
            type.setRetireReason(reason);
            return repository.save(type);
        }
        return null;
    }
}

