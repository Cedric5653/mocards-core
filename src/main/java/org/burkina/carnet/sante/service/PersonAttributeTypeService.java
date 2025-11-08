package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.PersonAttributeType;
import org.burkina.carnet.sante.repository.PersonAttributeTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PersonAttributeTypeService {
    
    @Autowired
    private PersonAttributeTypeRepository repository;
    
    public PersonAttributeType save(PersonAttributeType attributeType) {
        return repository.save(attributeType);
    }
    
    public PersonAttributeType update(PersonAttributeType attributeType) {
        return repository.save(attributeType);
    }
    
    public Optional<PersonAttributeType> findById(Integer id) {
        return repository.findById(id);
    }
    
    public Optional<PersonAttributeType> findByUuid(String uuid) {
        return repository.findByUuid(uuid);
    }
    
    public Optional<PersonAttributeType> findByName(String name) {
        return repository.findByName(name);
    }
    
    public List<PersonAttributeType> findAll() {
        return repository.findAll();
    }
    
    public List<PersonAttributeType> findAllActive() {
        return repository.findByRetiredFalse();
    }
    
    public void delete(Integer id) {
        repository.deleteById(id);
    }
    
    public PersonAttributeType retire(Integer id, String reason) {
        Optional<PersonAttributeType> attributeTypeOpt = repository.findById(id);
        if (attributeTypeOpt.isPresent()) {
            PersonAttributeType attributeType = attributeTypeOpt.get();
            attributeType.setRetired(true);
            attributeType.setRetireReason(reason);
            return repository.save(attributeType);
        }
        return null;
    }
}

