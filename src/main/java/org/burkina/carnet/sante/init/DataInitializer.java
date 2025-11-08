package org.burkina.carnet.sante.init;

import org.burkina.carnet.sante.entity.Privilege;
import org.burkina.carnet.sante.service.PrivilegeService;
import org.burkina.carnet.sante.service.RoleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PrivilegeService privilegeService;
    private final RoleService roleService;

    public DataInitializer(PrivilegeService privilegeService, RoleService roleService) {
        this.privilegeService = privilegeService;
        this.roleService = roleService;
    }

    @Override
    public void run(String... args) throws Exception {
        // if no privileges exist, create defaults
        if (privilegeService.getAllPrivileges().isEmpty()) {
            String[] pnames = new String[]{
                    "View Patients","Add Patients","Edit Patients","Delete Patients",
                    "View Encounters","Add Encounters","Edit Encounters","Delete Encounters",
                    "View Observations","Add Observations","Edit Observations","Delete Observations",
                    "View Orders","Add Orders","Edit Orders","Delete Orders",
                    "View Concepts","Manage Concepts","View Users","Manage Users",
                    "View Roles","Manage Roles","Purge Data","System Administration"
            };
            for (String pn : pnames) {
                Privilege p = new Privilege();
                p.setPrivilege(pn);
                p.setDescription(pn + " (auto-created)");
                privilegeService.createPrivilege(p);
            }
        }

        // Create basic roles if absent
        if (roleService.getRoleWithPrivileges("System Administrator") == null) {
            java.util.Set<String> all = new java.util.HashSet<>();
            privilegeService.getAllPrivileges().forEach(pr -> all.add(pr.getPrivilege()));
            roleService.createRole("System Administrator", "Full system access", all);
        }
        if (roleService.getRoleWithPrivileges("Physician") == null) {
            Set<String> physician = Set.of("View Patients","Add Patients","Edit Patients","View Encounters","Add Encounters","Edit Encounters","View Observations","Add Observations","Edit Observations","View Orders");
            roleService.createRole("Physician", "Doctor role", physician);
        }
        if (roleService.getRoleWithPrivileges("Nurse") == null) {
            Set<String> nurse = Set.of("View Patients","View Encounters","View Observations");
            roleService.createRole("Nurse", "Nurse role", nurse);
        }
    }
}
