package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Program;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProgramRepository extends JpaRepository<Program, Integer> {
    Optional<Program> findByUuid(String uuid);
    Optional<Program> findByName(String name);
    List<Program> findByRetiredFalse();
}

