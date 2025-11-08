package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Cohort;
import org.burkina.carnet.sante.repository.CohortRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CohortService {
    
    @Autowired
    private CohortRepository repository;
    
    public Cohort save(Cohort cohort) { return repository.save(cohort); }
    public Cohort update(Cohort cohort) { return repository.save(cohort); }
    public Optional<Cohort> findById(Integer id) { return repository.findById(id); }
    public Optional<Cohort> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public Optional<Cohort> findByName(String name) { return repository.findByName(name); }
    public List<Cohort> findAll() { return repository.findAll(); }
    public List<Cohort> findAllActive() { return repository.findByVoidedFalse(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

