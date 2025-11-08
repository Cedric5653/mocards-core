package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VisitService {
    
    @Autowired
    private VisitRepository visitRepository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private LocationRepository locationRepository;
    
    public Visit createVisit(Integer patientId, Integer visitType, 
                            Integer locationId, Integer creator) {
        // Charger les entités liées
        Patient patient = patientRepository.findById(patientId)
            .orElseThrow(() -> new RuntimeException("Patient not found"));
        
        Location location = locationId != null ? 
            locationRepository.findById(locationId).orElse(null) : null;
        
        Visit visit = new Visit();
        visit.setPatient(patient);
        visit.setVisitType(visitType);
        visit.setLocation(location);
        visit.setDateStarted(LocalDateTime.now());
        visit.setCreator(creator);
        
        return visitRepository.save(visit);
    }
    
    public Optional<Visit> findByUuid(String uuid) {
        return visitRepository.findByUuid(uuid);
    }
    
    public List<Visit> findByPatientId(Integer patientId) {
        return visitRepository.findByPatient_PatientId(patientId);
    }
    
    public List<Visit> findAll() {
        return visitRepository.findAll();
    }
    
    public Optional<Visit> findById(Integer visitId) {
        return visitRepository.findById(visitId);
    }
    
    public Visit save(Visit visit) {
        return visitRepository.save(visit);
    }
    
    public Visit endVisit(Integer visitId, LocalDateTime dateStopped) {
        return visitRepository.findById(visitId).map(visit -> {
            visit.setDateStopped(dateStopped);
            return visitRepository.save(visit);
        }).orElseThrow(() -> new RuntimeException("Visit not found: " + visitId));
    }
}

