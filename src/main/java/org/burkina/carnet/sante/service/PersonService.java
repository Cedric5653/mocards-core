package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Person;
import org.burkina.carnet.sante.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Service de gestion des personnes
 */
@Service
public class PersonService {
    
    @Autowired
    private PersonRepository personRepository;
    
    public Person createPerson(String gender, LocalDate birthdate, Integer creator) {
        Person person = new Person();
        person.setGender(gender);
        person.setBirthdate(birthdate);
        person.setCreator(creator);
        
        return personRepository.save(person);
    }
    
    public Optional<Person> findByUuid(String uuid) {
        return personRepository.findByUuid(uuid);
    }
    
    public Optional<Person> findById(Integer personId) {
        return personRepository.findById(personId);
    }
    
    public List<Person> findAll() {
        return personRepository.findAll();
    }
    
    public Person save(Person person) {
        return personRepository.save(person);
    }
}

