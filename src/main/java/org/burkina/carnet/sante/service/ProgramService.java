package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Program;
import org.burkina.carnet.sante.repository.ProgramRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProgramService {
    
    @Autowired
    private ProgramRepository repository;
    
    public Program save(Program program) { return repository.save(program); }
    public Program update(Program program) { return repository.save(program); }
    public Optional<Program> findById(Integer id) { return repository.findById(id); }
    public Optional<Program> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public Optional<Program> findByName(String name) { return repository.findByName(name); }
    public List<Program> findAll() { return repository.findAll(); }
    public List<Program> findAllActive() { return repository.findByRetiredFalse(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

