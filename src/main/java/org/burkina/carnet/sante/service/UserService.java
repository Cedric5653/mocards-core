package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.User;
import org.burkina.carnet.sante.entity.Person;
import org.burkina.carnet.sante.repository.UserRepository;
import org.burkina.carnet.sante.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service de gestion des utilisateurs
 */
@Service
@Transactional
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PersonRepository personRepository;
    
    public User createUser(String username, String password, String systemId, Integer personId) {
        Person person = personRepository.findById(personId)
            .orElseThrow(() -> new RuntimeException("Person not found: " + personId));
        
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setSystemId(systemId);
        user.setPerson(person);
        user.setCreator(1);
        
        return userRepository.save(user);
    }
    
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    public Optional<User> findByUuid(String uuid) {
        return userRepository.findByUuid(uuid);
    }
    
    public Boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
    
    public List<User> findAll() {
        return userRepository.findAll();
    }
    
    public Page<User> findAll(Pageable pageable) {
        return userRepository.findAll(pageable);
    }
    
    public User save(User user) {
        return userRepository.save(user);
    }
}

