package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.entity.Privilege;
import org.burkina.carnet.sante.entity.Role;
import org.burkina.carnet.sante.service.PrivilegeService;
import org.burkina.carnet.sante.service.RoleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Set;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
public class RoleControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PrivilegeService privilegeService;

    @Autowired
    private RoleService roleService;

    @BeforeEach
    void setup() {
        // ensure the TMP_PRIV exists
        Privilege p = new Privilege();
        p.setPrivilege("INT_PRIV");
        p.setDescription("Integration priv");
        privilegeService.createPrivilege(p);
    }

    @Test
    void listPrivileges_and_createRole_endpoints() throws Exception {
        // list privileges
        mockMvc.perform(get("/api/roles/privileges").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.privilege=='INT_PRIV')].privilege").exists());

        // create role
        String body = "{\"name\":\"INT_ROLE\",\"description\":\"int role\",\"privileges\":[\"INT_PRIV\"]}";
        mockMvc.perform(post("/api/roles").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.role").value("INT_ROLE"));
    }
}
