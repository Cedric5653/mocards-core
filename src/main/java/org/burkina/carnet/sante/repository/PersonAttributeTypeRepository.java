package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.PersonAttributeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonAttributeTypeRepository extends JpaRepository<PersonAttributeType, Integer> {
    Optional<PersonAttributeType> findByUuid(String uuid);
    Optional<PersonAttributeType> findByName(String name);
    List<PersonAttributeType> findByRetiredFalse();
}

