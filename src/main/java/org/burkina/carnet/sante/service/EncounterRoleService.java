package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.EncounterRole;
import org.burkina.carnet.sante.repository.EncounterRoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EncounterRoleService {
    @Autowired
    private EncounterRoleRepository repository;
    
    public EncounterRole save(EncounterRole role) { return repository.save(role); }
    public EncounterRole update(EncounterRole role) { return repository.save(role); }
    public Optional<EncounterRole> findById(Integer id) { return repository.findById(id); }
    public Optional<EncounterRole> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public Optional<EncounterRole> findByName(String name) { return repository.findByName(name); }
    public List<EncounterRole> findAll() { return repository.findAll(); }
    public List<EncounterRole> findAllActive() { return repository.findByRetiredFalse(); }
    public void delete(Integer id) { repository.deleteById(id); }
}


