package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Privilege;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class PrivilegeServiceTest {

    @Autowired
    private PrivilegeService privilegeService;

    @Test
    void createAndFindPrivilege() {
        Privilege p = new Privilege();
        p.setPrivilege("TEST_PRIV");
        p.setDescription("Test privilege");
        Privilege saved = privilegeService.createPrivilege(p);
        assertNotNull(saved.getPrivilegeId());

        Privilege found = privilegeService.getPrivilegeByName("TEST_PRIV");
        assertNotNull(found);
        assertEquals("TEST_PRIV", found.getPrivilege());
    }
}
