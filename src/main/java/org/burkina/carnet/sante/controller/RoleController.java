package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.entity.Role;
import org.burkina.carnet.sante.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping("/{roleName}")
    public ResponseEntity<Role> getRole(@PathVariable String roleName) {
        Role r = roleService.getRoleWithPrivileges(roleName);
        if (r == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(r);
    }

    @GetMapping
    public ResponseEntity<java.util.List<Role>> listRoles() {
        java.util.List<Role> roles = roleService.getAllRoles();
        return ResponseEntity.ok(roles);
    }

    @GetMapping("/privileges")
    public ResponseEntity<java.util.List<org.burkina.carnet.sante.entity.Privilege>> listPrivileges() {
        return ResponseEntity.ok(roleService.getAllPrivileges());
    }

    @PostMapping("/{roleName}/assign/{privilege}")
    public ResponseEntity<?> assignPrivilege(@PathVariable String roleName, @PathVariable String privilege) {
        roleService.assignPrivilegeToRole(roleName, privilege);
        return ResponseEntity.ok().build();
    }

    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody CreateRoleRequest req) {
        Role r = roleService.createRole(req.name, req.description, req.privileges);
        return ResponseEntity.ok(r);
    }

    static class CreateRoleRequest {
        public String name;
        public String description;
        public Set<String> privileges;
    }
}

