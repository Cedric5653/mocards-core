package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.PersonAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonAttributeRepository extends JpaRepository<PersonAttribute, Integer> {
    Optional<PersonAttribute> findByUuid(String uuid);
    List<PersonAttribute> findByPerson_PersonId(Integer personId);
    List<PersonAttribute> findByPerson_PersonIdAndVoidedFalse(Integer personId);
    List<PersonAttribute> findByAttributeType_PersonAttributeTypeId(Integer attributeTypeId);
}

