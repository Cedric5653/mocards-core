package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.PersonName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonNameRepository extends JpaRepository<PersonName, Integer> {
    Optional<PersonName> findByUuid(String uuid);
    List<PersonName> findByPerson_PersonId(Integer personId);
    Optional<PersonName> findByPerson_PersonIdAndPreferredTrue(Integer personId);
}

