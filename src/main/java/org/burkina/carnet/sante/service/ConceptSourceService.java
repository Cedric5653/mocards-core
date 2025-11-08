package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.ConceptSource;
import org.burkina.carnet.sante.repository.ConceptSourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ConceptSourceService {
    
    @Autowired
    private ConceptSourceRepository repository;
    
    public ConceptSource save(ConceptSource source) { return repository.save(source); }
    public ConceptSource update(ConceptSource source) { return repository.save(source); }
    public Optional<ConceptSource> findById(Integer id) { return repository.findById(id); }
    public Optional<ConceptSource> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public Optional<ConceptSource> findByName(String name) { return repository.findByName(name); }
    public Optional<ConceptSource> findByUniqueId(String uniqueId) { return repository.findByUniqueId(uniqueId); }
    public List<ConceptSource> findAll() { return repository.findAll(); }
    public List<ConceptSource> findAllActive() { return repository.findByRetiredFalse(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

