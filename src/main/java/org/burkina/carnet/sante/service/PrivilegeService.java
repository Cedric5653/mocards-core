package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Privilege;
import org.burkina.carnet.sante.repository.PrivilegeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PrivilegeService {

    private final PrivilegeRepository privilegeRepository;

    public PrivilegeService(PrivilegeRepository privilegeRepository) {
        this.privilegeRepository = privilegeRepository;
    }

    public Privilege getPrivilegeByName(String privilege) {
        return privilegeRepository.findByPrivilege(privilege);
    }

    public List<Privilege> getAllPrivileges() {
        return privilegeRepository.findByRetiredFalse();
    }

    public Privilege createPrivilege(Privilege p) {
        if (p.getUuid() == null) p.setUuid(UUID.randomUUID().toString());
        if (p.getDateCreated() == null) p.setDateCreated(LocalDateTime.now());
        return privilegeRepository.save(p);
    }
}
