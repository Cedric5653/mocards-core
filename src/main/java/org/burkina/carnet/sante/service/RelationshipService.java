package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Person;
import org.burkina.carnet.sante.entity.Relationship;
import org.burkina.carnet.sante.entity.RelationshipType;
import org.burkina.carnet.sante.repository.PersonRepository;
import org.burkina.carnet.sante.repository.RelationshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RelationshipService {
    
    @Autowired
    private RelationshipRepository repository;
    
    @Autowired
    private PersonRepository personRepository;
    
    @Autowired
    private RelationshipTypeService typeService;
    
    public Relationship save(Relationship relationship) {
        // Charger personA
        if (relationship.getPersonA() != null && relationship.getPersonA().getPersonId() != null) {
            Optional<Person> personAOpt = personRepository.findById(relationship.getPersonA().getPersonId());
            if (personAOpt.isPresent()) {
                relationship.setPersonA(personAOpt.get());
            }
        }
        
        // Charger personB
        if (relationship.getPersonB() != null && relationship.getPersonB().getPersonId() != null) {
            Optional<Person> personBOpt = personRepository.findById(relationship.getPersonB().getPersonId());
            if (personBOpt.isPresent()) {
                relationship.setPersonB(personBOpt.get());
            }
        }
        
        // Charger relationshipType
        if (relationship.getRelationshipType() != null && relationship.getRelationshipType().getRelationshipTypeId() != null) {
            Optional<RelationshipType> typeOpt = typeService.findById(relationship.getRelationshipType().getRelationshipTypeId());
            if (typeOpt.isPresent()) {
                relationship.setRelationshipType(typeOpt.get());
            }
        }
        
        return repository.save(relationship);
    }
    
    public Relationship update(Relationship relationship) {
        return repository.save(relationship);
    }
    
    public Optional<Relationship> findById(Integer id) {
        return repository.findById(id);
    }
    
    public Optional<Relationship> findByUuid(String uuid) {
        return repository.findByUuid(uuid);
    }
    
    public List<Relationship> findByPersonA(Integer personId) {
        return repository.findByPersonA_PersonId(personId);
    }
    
    public List<Relationship> findByPersonB(Integer personId) {
        return repository.findByPersonB_PersonId(personId);
    }
    
    public List<Relationship> findActiveByPersonA(Integer personId) {
        return repository.findByPersonA_PersonIdAndVoidedFalse(personId);
    }
    
    public List<Relationship> findActiveByPersonB(Integer personId) {
        return repository.findByPersonB_PersonIdAndVoidedFalse(personId);
    }
    
    public List<Relationship> findByType(Integer typeId) {
        return repository.findByRelationshipType_RelationshipTypeId(typeId);
    }
    
    public List<Relationship> findAll() {
        return repository.findAll();
    }
    
    public void delete(Integer id) {
        repository.deleteById(id);
    }
    
    public Relationship voidRelationship(Integer id, String reason) {
        Optional<Relationship> relationshipOpt = repository.findById(id);
        if (relationshipOpt.isPresent()) {
            Relationship relationship = relationshipOpt.get();
            relationship.setVoided(true);
            relationship.setVoidReason(reason);
            return repository.save(relationship);
        }
        return null;
    }
}

