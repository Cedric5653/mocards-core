package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.CohortMembership;
import org.burkina.carnet.sante.repository.CohortMembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CohortMembershipService {
    
    @Autowired
    private CohortMembershipRepository repository;
    
    public CohortMembership save(CohortMembership membership) { return repository.save(membership); }
    public CohortMembership update(CohortMembership membership) { return repository.save(membership); }
    public Optional<CohortMembership> findById(Integer id) { return repository.findById(id); }
    public Optional<CohortMembership> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public List<CohortMembership> findByCohortId(Integer cohortId) { return repository.findByCohort_CohortId(cohortId); }
    public List<CohortMembership> findByPatientId(Integer patientId) { return repository.findByPatient_PatientId(patientId); }
    public List<CohortMembership> findAllActive() { return repository.findByVoidedFalse(); }
    public List<CohortMembership> findAll() { return repository.findAll(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

