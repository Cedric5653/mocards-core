package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
    Role findByRole(String role);
    
    @Query("SELECT r FROM Role r LEFT JOIN FETCH r.privileges WHERE r.role = :role")
    Role findByRoleWithPrivileges(String role);

    List<Role> findByRetiredFalse();
}
