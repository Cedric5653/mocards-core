package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Role;
import org.burkina.carnet.sante.entity.Privilege;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class RoleServiceTest {

    @Autowired
    private RoleService roleService;

    @Autowired
    private PrivilegeService privilegeService;

    @Test
    void createRoleWithPrivileges() {
        // ensure a privilege exists
        Privilege p = new Privilege();
        p.setPrivilege("TMP_PRIV");
        p.setDescription("Tmp priv");
        privilegeService.createPrivilege(p);

        Role r = roleService.createRole("TMP_ROLE", "temp role", Set.of("TMP_PRIV"));
        assertNotNull(r);
        assertEquals("TMP_ROLE", r.getRole());
        assertTrue(r.getPrivileges().stream().anyMatch(pp -> "TMP_PRIV".equals(pp.getPrivilege())));
    }
}
