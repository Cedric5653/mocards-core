package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Privilege;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrivilegeRepository extends JpaRepository<Privilege, Integer> {
    Privilege findByPrivilege(String privilege);
    List<Privilege> findByRetiredFalse();
}
