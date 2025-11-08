package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.VisitType;
import org.burkina.carnet.sante.repository.VisitTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VisitTypeService {
    @Autowired
    private VisitTypeRepository repository;
    
    public VisitType save(VisitType visitType) { return repository.save(visitType); }
    public VisitType update(VisitType visitType) { return repository.save(visitType); }
    public Optional<VisitType> findById(Integer id) { return repository.findById(id); }
    public Optional<VisitType> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public Optional<VisitType> findByName(String name) { return repository.findByName(name); }
    public List<VisitType> findAll() { return repository.findAll(); }
    public List<VisitType> findAllActive() { return repository.findByRetiredFalse(); }
    public void delete(Integer id) { repository.deleteById(id); }
}


