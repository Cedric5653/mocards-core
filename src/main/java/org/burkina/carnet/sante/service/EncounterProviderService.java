package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Encounter;
import org.burkina.carnet.sante.entity.EncounterProvider;
import org.burkina.carnet.sante.entity.EncounterRole;
import org.burkina.carnet.sante.entity.Provider;
import org.burkina.carnet.sante.repository.EncounterProviderRepository;
import org.burkina.carnet.sante.repository.EncounterRepository;
import org.burkina.carnet.sante.repository.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EncounterProviderService {
    @Autowired
    private EncounterProviderRepository repository;
    
    @Autowired
    private EncounterRepository encounterRepository;
    
    @Autowired
    private ProviderRepository providerRepository;
    
    @Autowired
    private EncounterRoleService encounterRoleService;
    
    public EncounterProvider save(EncounterProvider encounterProvider) {
        if (encounterProvider.getEncounter() != null && encounterProvider.getEncounter().getEncounterId() != null) {
            encounterRepository.findById(encounterProvider.getEncounter().getEncounterId()).ifPresent(encounterProvider::setEncounter);
        }
        if (encounterProvider.getProvider() != null && encounterProvider.getProvider().getProviderId() != null) {
            providerRepository.findById(encounterProvider.getProvider().getProviderId()).ifPresent(encounterProvider::setProvider);
        }
        if (encounterProvider.getEncounterRole() != null && encounterProvider.getEncounterRole().getEncounterRoleId() != null) {
            encounterRoleService.findById(encounterProvider.getEncounterRole().getEncounterRoleId()).ifPresent(encounterProvider::setEncounterRole);
        }
        return repository.save(encounterProvider);
    }
    
    public EncounterProvider update(EncounterProvider encounterProvider) { return repository.save(encounterProvider); }
    public Optional<EncounterProvider> findById(Integer id) { return repository.findById(id); }
    public Optional<EncounterProvider> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public List<EncounterProvider> findByEncounterId(Integer encounterId) { return repository.findByEncounter_EncounterId(encounterId); }
    public List<EncounterProvider> findByProviderId(Integer providerId) { return repository.findByProvider_ProviderId(providerId); }
    public List<EncounterProvider> findAll() { return repository.findAll(); }
    public void delete(Integer id) { repository.deleteById(id); }
}


