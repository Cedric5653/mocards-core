package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.PersonAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonAddressRepository extends JpaRepository<PersonAddress, Integer> {
    Optional<PersonAddress> findByUuid(String uuid);
    
    List<PersonAddress> findByPersonPersonId(Integer personId);
    List<PersonAddress> findByPersonPersonIdAndVoidedFalse(Integer personId);
    Optional<PersonAddress> findByPersonPersonIdAndPreferredTrue(Integer personId);
}

