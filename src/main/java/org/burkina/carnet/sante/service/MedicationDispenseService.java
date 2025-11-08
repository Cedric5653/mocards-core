package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MedicationDispenseService {
    
    @Autowired
    private MedicationDispenseRepository repository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private EncounterRepository encounterRepository;
    
    @Autowired
    private ConceptRepository conceptRepository;
    
    @Autowired
    private DrugRepository drugRepository;
    
    @Autowired
    private LocationRepository locationRepository;
    
    @Autowired
    private ProviderRepository providerRepository;
    
    @Autowired
    private DrugOrderService drugOrderService;
    
    public MedicationDispense save(MedicationDispense dispense) {
        return repository.save(dispense);
    }
    
    public MedicationDispense update(MedicationDispense dispense) { return repository.save(dispense); }
    public Optional<MedicationDispense> findById(Integer id) { return repository.findById(id); }
    public Optional<MedicationDispense> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public List<MedicationDispense> findByPatientId(Integer patientId) { return repository.findByPatient_PatientId(patientId); }
    public List<MedicationDispense> findByEncounterId(Integer encounterId) { return repository.findByEncounter_EncounterId(encounterId); }
    public List<MedicationDispense> findByDrugId(Integer drugId) { return repository.findByDrug_DrugId(drugId); }
    public List<MedicationDispense> findAll() { return repository.findAll(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

