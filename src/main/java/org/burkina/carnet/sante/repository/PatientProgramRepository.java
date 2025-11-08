package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.PatientProgram;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientProgramRepository extends JpaRepository<PatientProgram, Integer> {
    Optional<PatientProgram> findByUuid(String uuid);
    List<PatientProgram> findByPatient_PatientId(Integer patientId);
    List<PatientProgram> findByProgram_ProgramId(Integer programId);
    List<PatientProgram> findByVoidedFalse();
}

