package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Person;
import org.burkina.carnet.sante.entity.PersonAttribute;
import org.burkina.carnet.sante.entity.PersonAttributeType;
import org.burkina.carnet.sante.repository.PersonAttributeRepository;
import org.burkina.carnet.sante.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PersonAttributeService {
    
    @Autowired
    private PersonAttributeRepository repository;
    
    @Autowired
    private PersonRepository personRepository;
    
    @Autowired
    private PersonAttributeTypeService attributeTypeService;
    
    public PersonAttribute save(PersonAttribute attribute) {
        // Assurez-vous que la personne existe
        if (attribute.getPerson() != null && attribute.getPerson().getPersonId() != null) {
            Optional<Person> personOpt = personRepository.findById(attribute.getPerson().getPersonId());
            if (personOpt.isPresent()) {
                attribute.setPerson(personOpt.get());
            }
        }
        
        // Assurez-vous que le type d'attribut existe
        if (attribute.getAttributeType() != null && attribute.getAttributeType().getPersonAttributeTypeId() != null) {
            Optional<PersonAttributeType> typeOpt = attributeTypeService.findById(attribute.getAttributeType().getPersonAttributeTypeId());
            if (typeOpt.isPresent()) {
                attribute.setAttributeType(typeOpt.get());
            }
        }
        
        return repository.save(attribute);
    }
    
    public PersonAttribute update(PersonAttribute attribute) {
        return repository.save(attribute);
    }
    
    public Optional<PersonAttribute> findById(Integer id) {
        return repository.findById(id);
    }
    
    public Optional<PersonAttribute> findByUuid(String uuid) {
        return repository.findByUuid(uuid);
    }
    
    public List<PersonAttribute> findByPersonId(Integer personId) {
        return repository.findByPerson_PersonId(personId);
    }
    
    public List<PersonAttribute> findActiveByPersonId(Integer personId) {
        return repository.findByPerson_PersonIdAndVoidedFalse(personId);
    }
    
    public List<PersonAttribute> findByAttributeTypeId(Integer attributeTypeId) {
        return repository.findByAttributeType_PersonAttributeTypeId(attributeTypeId);
    }
    
    public List<PersonAttribute> findAll() {
        return repository.findAll();
    }
    
    public void delete(Integer id) {
        repository.deleteById(id);
    }
    
    public PersonAttribute voidAttribute(Integer id, String reason) {
        Optional<PersonAttribute> attributeOpt = repository.findById(id);
        if (attributeOpt.isPresent()) {
            PersonAttribute attribute = attributeOpt.get();
            attribute.setVoided(true);
            attribute.setVoidReason(reason);
            return repository.save(attribute);
        }
        return null;
    }
}

