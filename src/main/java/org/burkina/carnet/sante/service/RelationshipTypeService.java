package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.RelationshipType;
import org.burkina.carnet.sante.repository.RelationshipTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RelationshipTypeService {
    
    @Autowired
    private RelationshipTypeRepository repository;
    
    public RelationshipType save(RelationshipType type) {
        return repository.save(type);
    }
    
    public RelationshipType update(RelationshipType type) {
        return repository.save(type);
    }
    
    public Optional<RelationshipType> findById(Integer id) {
        return repository.findById(id);
    }
    
    public Optional<RelationshipType> findByUuid(String uuid) {
        return repository.findByUuid(uuid);
    }
    
    public List<RelationshipType> findAll() {
        return repository.findAll();
    }
    
    public List<RelationshipType> findAllActive() {
        return repository.findByRetiredFalse();
    }
    
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}

