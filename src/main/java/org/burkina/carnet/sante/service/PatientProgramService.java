package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.PatientProgram;
import org.burkina.carnet.sante.repository.PatientProgramRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PatientProgramService {
    
    @Autowired
    private PatientProgramRepository repository;
    
    public PatientProgram save(PatientProgram patientProgram) { return repository.save(patientProgram); }
    public PatientProgram update(PatientProgram patientProgram) { return repository.save(patientProgram); }
    public Optional<PatientProgram> findById(Integer id) { return repository.findById(id); }
    public Optional<PatientProgram> findByUuid(String uuid) { return repository.findByUuid(uuid); }
    public List<PatientProgram> findByPatientId(Integer patientId) { return repository.findByPatient_PatientId(patientId); }
    public List<PatientProgram> findByProgramId(Integer programId) { return repository.findByProgram_ProgramId(programId); }
    public List<PatientProgram> findAllActive() { return repository.findByVoidedFalse(); }
    public List<PatientProgram> findAll() { return repository.findAll(); }
    public void delete(Integer id) { repository.deleteById(id); }
}

