package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Privilege;
import org.burkina.carnet.sante.entity.Role;
import org.burkina.carnet.sante.repository.PrivilegeRepository;
import org.burkina.carnet.sante.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RoleService {

    private final RoleRepository roleRepository;
    private final PrivilegeRepository privilegeRepository;

    public RoleService(RoleRepository roleRepository, PrivilegeRepository privilegeRepository) {
        this.roleRepository = roleRepository;
        this.privilegeRepository = privilegeRepository;
    }

    public Role getRoleWithPrivileges(String roleName) {
        return roleRepository.findByRoleWithPrivileges(roleName);
    }

    public java.util.List<Role> getAllRoles() {
        return roleRepository.findByRetiredFalse();
    }

    public java.util.List<Privilege> getAllPrivileges() {
        return privilegeRepository.findByRetiredFalse();
    }

    public Role createRole(String roleName, String description, Set<String> privilegeNames) {
        Role role = new Role();
        role.setRole(roleName);
        role.setDescription(description);
        role.setUuid(UUID.randomUUID().toString());

        Set<Privilege> privileges = (privilegeNames == null) ? new HashSet<>() :
                privilegeNames.stream().map(privilegeRepository::findByPrivilege).filter(p -> p != null).collect(Collectors.toSet());

        role.setPrivileges(privileges);
        return roleRepository.save(role);
    }

    public void assignPrivilegeToRole(String roleName, String privilegeName) {
        Role role = getRoleWithPrivileges(roleName);
        Privilege p = privilegeRepository.findByPrivilege(privilegeName);
        if (role != null && p != null) {
            role.getPrivileges().add(p);
            roleRepository.save(role);
        }
    }
}
