package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

@Entity
@Table(name = "privilege")
public class Privilege extends BaseMocardMetadata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer privilegeId;

    @Column(nullable = false, unique = true, length = 250)
    private String privilege;

    @Column(length = 1000)
    private String description;

    public Integer getPrivilegeId() { return privilegeId; }
    public void setPrivilegeId(Integer privilegeId) { this.privilegeId = privilegeId; }

    public String getPrivilege() { return privilege; }
    public void setPrivilege(String privilege) { this.privilege = privilege; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
